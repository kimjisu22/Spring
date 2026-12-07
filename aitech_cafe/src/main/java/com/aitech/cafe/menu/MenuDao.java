package com.aitech.cafe.menu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MenuDao {
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	public MenuDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	
	public List<MenuVo> getAllMenu() {
		String sql = "SELECT * FROM menu ORDER BY mn_no";
		return jdbcTemplate.query(sql, new MenuRowMapper());
	}
	
	// 검색
	
	public List<MenuVo> searchMenu(String searchTxt) {
		String sql = "SELECT * FROM menu WHERE mn_name LIKE ? ORDER BY mn_no";
		return jdbcTemplate.query(sql, new MenuRowMapper(), "%" + searchTxt + "%");
	}


	// 주문하기
	// 한건이라 List를 뺐음
	public MenuVo getDetailMenu(int mn_no) {
		String sql = "SELECT * FROM menu WHERE mn_no = ?";
		try {
			return jdbcTemplate.queryForObject(sql, new MenuRowMapper(), mn_no);
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
	}
	
	
	//메뉴관리 품절 전환
	public void updateMenuSale(int mn_no, int mn_sale) {
		String sql = "UPDATE menu SET mn_sale = ?, mn_mod_date = now() WHERE mn_no = ?";
		jdbcTemplate.update(sql, mn_sale, mn_no);
	}

	
	// 사진 업로드
	public void insertMenu(MenuVo menuVo) {
		String sql = "INSERT INTO menu(mn_name, mn_price, mn_desc, mn_img, mn_sale,"
				+ "mn_reg_date, mn_mod_date) VALUES(?, ?, ? ,? ,1,now(),now())";
		jdbcTemplate.update(sql, menuVo.getMn_name(), menuVo.getMn_price(),
				menuVo.getMn_desc(), menuVo.getMn_img());
	}
	
	
	//수정
	public void updateMenu(MenuVo menuVo) {
		String sql = "UPDATE menu SET mn_name = ?, mn_price = ?, mn_desc = ?, " +
					"mn_img = ?, mn_mod_date = now() WHERE mn_no = ? ";
		jdbcTemplate.update(sql, menuVo.getMn_name(), menuVo.getMn_price(),
				menuVo.getMn_desc(), menuVo.getMn_img(), menuVo.getMn_no());
	}
	
	//삭제
	public void deleteMenu(int mn_no) {
		String sql = "DELETE FROM menu WHERE mn_no = ?";
		jdbcTemplate.update(sql, mn_no);
	}
	
}
