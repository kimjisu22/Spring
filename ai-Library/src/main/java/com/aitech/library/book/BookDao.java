package com.aitech.library.book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//private DataSource dataSource; 이거 만들고 alt shift s o
//@Autowired 주입
// insertBook 메소드 만들기
// Controller가서 리퀘스트 맵핑
import javax.sql.DataSource;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookDao {
	private DataSource dataSource;
	private JdbcTemplate jdbcTemplate;
	
	@Autowired
	public BookDao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

		
	
//	@Autowired
//	public BookDao(DataSource dataSource) {
//		this.dataSource = dataSource;
//	}

	
	
	public void insertBook(BookVO bookVo) {
		String sql = "INSERT INTO book(b_name, b_author, b_publisher, b_publisher_year, " 
				+ "b_isbn, b_call_number, b_rental_able, b_img ,b_reg_date, b_mode_date) " 
				+ "VALUES(?,?,?,?,?,?,?,?, now(), now())";
		
		jdbcTemplate.update(sql, bookVo.getB_name(), bookVo.getB_author(),
				bookVo.getB_publisher(), bookVo.getB_publisher_year(), bookVo.getB_isbn(),
				bookVo.getB_call_number(), bookVo.getB_rental_able(), bookVo.getB_img());
		
		
//		try {
//			Connection conn = dataSource.getConnection();
//			PreparedStatement pstmt = conn.prepareStatement(sql);
//			pstmt.setString(1,  "JDBC로 입력한 책");
//			pstmt.setString(2,  "홍길동");
//			pstmt.setInt(3,1);
//			pstmt.executeUpdate();
//			conn.close();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}

	
	}
	
	public List<BookVO> getAllBook() {
		String sql = "SELECT * from book ORDER BY b_no";
//		List<BookVO> books = new ArrayList<>(); //이제 조회할건데 리스트 필요없어서 얘도 삭제
//		
//		try {
//			Connection conn = dataSource.getConnection();
//			PreparedStatement pstmt = conn.prepareStatement(sql);
//			ResultSet rs = pstmt.executeQuery();
//			while (rs.next()) {
//				BookVO book = new BookVO();
//				book.setB_no(rs.getInt("b_no"));
//				book.setB_name(rs.getString("b_name"));
//				book.setB_author(rs.getString("b_author"));
//				book.setB_publisher(rs.getString("b_publisher"));
//				book.setB_publisher_year(rs.getString("b_publisher_year"));
//				book.setB_isbn(rs.getString("b_isbn"));
//				book.setB_call_number(rs.getString("b_call_number"));
//				book.setB_rental_able(rs.getInt("b_rental_able"));
//				book.setB_img(rs.getString("b_img"));
//				books.add(book);
//			}
//			
//		}catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return books; //얘도 조회할 때는 리스트 필요없어서 삭제
		return jdbcTemplate.query(sql, new BookRowMapper());
	}
	
	public BookVO getDetailBook(int b_no) {
		String sql = "SELECT * FROM book WHERE b_no = ?";
		try {
			return jdbcTemplate.queryForObject(sql, new BookRowMapper(), b_no);
		} catch (EmptyResultDataAccessException e) {
			return null;
		}
		
	}



	public void updateBook(BookVO bookVo) {
			String sql = "UPDATE book SET b_name = ?, b_author=?, b_publisher=?,"
					+ "b_publisher_year=?, b_isbn=?, b_call_number=?, b_rental_able=?, "
					+ "b_img=? ,b_reg_date= now(), b_mode_date=now() WHERE b_no=?" ;
			
			jdbcTemplate.update(sql, bookVo.getB_name(), bookVo.getB_author(), bookVo.getB_publisher(),
					bookVo.getB_publisher_year(), bookVo.getB_isbn(), bookVo.getB_call_number(), 
					bookVo.getB_rental_able(), bookVo.getB_img(), bookVo.getB_no());
		
	}
	
	public void deletebook(int b_no) {
		String sql = "DELETE FROM book WHERE b_no = ?";
		jdbcTemplate.update(sql, b_no);
	}



	public List<BookVO> searchBook(String searchTxt) {
		String sql = "SELECT * FROM book WHERE b_name LIKE ? ORDER BY b_no";
		return jdbcTemplate.query(sql, new BookRowMapper(), "%" + searchTxt + "%");
	}

	// 도서 대출
	public void insertRentalBook(int b_no, int m_no) {
		String sql = "INSERT INTO rentalbook(b_no, m_no, rb_start_date,"
				+ " rb_reg_date, rb_mode_date)"
					+ "VALUES(?, ?, now(), now(), now())";
		jdbcTemplate.update(sql, b_no, m_no);
	}

	// 도서 대출
	public void updateRentalAble(int b_no, int b_rental_able) {
		String sql = "UPDATE book SET b_rental_able = ? WHERE b_no = ?";
		jdbcTemplate.update(sql, b_rental_able, b_no);
	}
	
	// 도서 대출
	public List<RentalBookVo> getMyRentalBook(int m_no) {
		String sql = "SELECT rb.rb_no, rb.b_no, "
				+ "DATE_FORMAT(rb.rb_start_date, '%Y-%m-%d') as rb_start_date, "
				+ "DATE_FORMAT(rb.rb_end_date, '%Y-%m-%d') as rb_end_date, "
				+ "b.b_name, b.b_call_number, b.b_img "
				+ "FROM rentalbook rb JOIN book b ON rb.b_no = b.b_no "
				+ "WHERE rb.m_no = ? ORDER BY rb.rb_no DESC";
		return jdbcTemplate.query(sql, new RentalBookRowMapper(), m_no);
				
				
	}

	// 도서 반납
	public void returnBook(int rb_no) {
		String sql = "UPDATE rentalbook SET rb_end_date = now(),"
				+ "rb_mode_date = now() WHERE rb_no = ?";
		jdbcTemplate.update(sql, rb_no);
	}
}
