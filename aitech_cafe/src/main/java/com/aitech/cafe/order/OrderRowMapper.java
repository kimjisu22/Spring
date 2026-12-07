package com.aitech.cafe.order;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class OrderRowMapper  implements RowMapper<OrderVo>{
	@Override
	public OrderVo mapRow(ResultSet rs, int rowNum) throws SQLException {
		OrderVo order = new OrderVo();
		order.setO_no(rs.getInt("o_no"));
		order.setMn_name(rs.getString("mn_name"));
		order.setMn_price(rs.getInt("mn_price"));
		order.setO_qty(rs.getInt("o_qty"));
		order.setO_req(rs.getString("o_req"));
		order.setO_reg_date(rs.getString("o_reg_date"));
		order.setO_status(rs.getInt("o_status"));
		order.setM_name(rs.getString("m_name"));
		
		return order;
	}
}
