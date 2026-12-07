package com.aitech.cafe.menu;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

// RowMapper -> 데이터베이스에서 조회한 데이터를 자바 객체(MenuVo)로 변환해주는 클래스
// mapRow -> 조회 결과의 한 행을 자바 객체로 변환하는 메서드
// ResultSet -> SQL 조회 결과가 들어 있는 객체
// rowNum -> 현재 처리 중인 행의 번호(0부터 시작)
public class MenuRowMapper implements RowMapper<MenuVo> {

	@Override
	public MenuVo mapRow(ResultSet rs, int rowNum) throws SQLException {
		MenuVo menu = new MenuVo();
		menu.setMn_no(rs.getInt("mn_no"));
		menu.setMn_name(rs.getString("mn_name"));
		menu.setMn_price(rs.getInt("mn_price"));
		menu.setMn_desc(rs.getString("mn_desc"));
		menu.setMn_img(rs.getString("mn_img"));
		menu.setMn_sale(rs.getInt("mn_sale"));
		
		return menu;
	}

}
