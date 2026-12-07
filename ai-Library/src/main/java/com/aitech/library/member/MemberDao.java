package com.aitech.library.member;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MemberDao {
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	public MemberDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	// 회원가입
	public void insertMember(memberVo memberVo) {
		String sql = "INSERT INTO member(m_id, m_pw, m_name, m_gender, "
				+ "m_mail, m_phone, m_role, m_reg_date, m_mode_date) "
				+ "VALUES(?,?,?,?,?,?,'USER',now(), now())";
		jdbcTemplate.update(sql, memberVo.getM_id(), memberVo.getM_pw(), memberVo.getM_name(),
				memberVo.getM_gender(), memberVo.getM_mail(), memberVo.getM_phone());
		
	}

	public int countById(String m_id) {
		String sql = "SELECT count(*) FROM member WHERE m_id =?";
		return jdbcTemplate.queryForObject(sql, Integer.class, m_id);    //(sql, Integer.class, 던져줄 파라미터);
	}

	//로그인
	public memberVo getMemberById(String m_id) {
		String sql = "SELECT * FROM member WHERE m_id = ?";
		try {
			return jdbcTemplate.queryForObject(sql, new MemberRowMapper(), m_id);
		} catch (EmptyResultDataAccessException e) {
			return null;
	
		}
	}

	//정보수정
	public memberVo getDetailMember(int m_no) {
		String sql = "SELECT * FROM member WHERE m_no = ?";
		try {
			return jdbcTemplate.queryForObject(sql, new MemberRowMapper(), m_no);
			
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
	}

	// 정보수정
	public void updateMember(memberVo memberVo) {
		String sql = "UPDATE member SET m_pw=? , m_name=?, m_gender=?, "
				+ "m_phone=?, m_mail=?, m_mode_date=now() WHERE m_no=?";
		jdbcTemplate.update(sql, memberVo.getM_pw(), memberVo.getM_name(), memberVo.getM_gender(),
				memberVo.getM_phone(), memberVo.getM_mail(), memberVo.getM_no());
	}
	
	public memberVo getMemberByIdMail(String m_id, String m_mail) {
		String sql = "SELECT * FROM member WHERE m_id = ? AND m_mail = ?";
		System.out.println(sql);
		System.out.println(m_id);
		System.out.println(m_mail);
		
		try {
			return jdbcTemplate.queryForObject(sql, new MemberRowMapper(), m_id, m_mail);
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
	}
	public void updatePassword(int m_no, String m_pw) {
		String sql = "UPDATE member SET m_pw = ? , m_mode_date = now() WHERE m_no = ?";
		jdbcTemplate.update(sql, m_pw, m_no);
		}
}
