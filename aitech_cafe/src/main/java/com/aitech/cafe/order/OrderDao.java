package com.aitech.cafe.order;

import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDao {
	private JdbcTemplate jdbcTemplate;

	public OrderDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	public void insertOrder(int mn_no, int m_no, int o_qty, String o_req) {
		String sql = "INSERT INTO orders(mn_no, m_no, o_qty, o_req, o_status, " +
				"o_reg_date, o_mod_date) VALUES(?, ?, ?, ?, 1, now(), now())";
		jdbcTemplate.update(sql, mn_no, m_no, o_qty, o_req);
	}
	
//	// 주문 내역 조회
//	public List<OrderVo> getMyOrders(int m_no) {
//		String sql = "SELECT o.o_no, mn.mn_name, mn.mn_price, o.o_qty, o.o_req, " +
//				 	"date_format(o.o_reg_date, '%Y-%m-%d %H:%i') as o_reg_date, " +
//				 	"o.o_status from orders o join menu mn on o.mn_no = mn.mn_no " +
//				 	"where o.m_no = ? order by o.o_no desc";
//		return jdbcTemplate.query(sql, new OrderRowMapper(), m_no);
//		// OrderVo로 sql복사해서 붙여넣기
//	}
	
	//취소
	public void cancelOrder(int o_no) {
		String sql = "UPDATE orders SET o_status = 0, o_mod_date = now() WHERE o_no = ?";
		jdbcTemplate.update(sql, o_no);
	}
	
	//에러 페이지
	public Integer getOrderStatus(int o_no) {
		String sql = "SELECT o_status FROM orders WHERE o_no = ? ";
		try {
			return jdbcTemplate.queryForObject(sql, Integer.class, o_no);
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
	}
	
	// 나의 주문이 맞는지 m_no가 맞는지
	public Integer getOrderOwner(int o_no) {
		String sql = "SELECT m_no FROM orders where o_no = ?";
		try {
			return jdbcTemplate.queryForObject(sql, Integer.class, o_no);
			
		} catch(EmptyResultDataAccessException e) {
			return null;
		}
	}
	
	// 주문 현황판 상태 전이
	public List<OrderVo> getMyOrders(int m_no) {
		String sql = "SELECT o.o_no, mn.mn_name, mn.mn_price, o.o_qty, o.o_req, "
				+ "DATE_FORMAT(o.o_reg_date, '%Y-%m-%d %H:%i') AS o_reg_date, o.o_status, mb.m_name "
				+ "FROM orders o JOIN menu mn ON o.mn_no = mn.mn_no "
				+ "JOIN member mb ON o.m_no = mb.m_no "
				+ "WHERE o.m_no = ? ORDER BY o.o_no DESC ";
		return jdbcTemplate.query(sql, new OrderRowMapper(), m_no);
	}
	
	public List<OrderVo> getAllOrders() {
		String sql = "SELECT o.o_no, mn.mn_name, mn.mn_price, o.o_qty, o.o_req, "
				+ "DATE_FORMAT(o.o_reg_date, '%Y-%m-%d %H:%i') AS o_reg_date, o.o_status, mb.m_name "
				+ "FROM orders o JOIN menu mn ON o.mn_no = mn.mn_no "
				+ "JOIN member mb ON o.m_no = mb.m_no "
				+ "ORDER BY o.o_no DESC ";
		return jdbcTemplate.query(sql, new OrderRowMapper());
	}
	
	public void updateOrderSatus(int o_no, int o_status) {
		String sql = "UPDATE orders SET o_status = ?, o_mod_date = now() WHERE o_no = ?";
		jdbcTemplate.update(sql, o_status, o_no);
	}
	
}
