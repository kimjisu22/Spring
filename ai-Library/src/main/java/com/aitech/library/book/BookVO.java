package com.aitech.library.book;
//db와 관련된거 데이터베이스에 있는 필드값 모두 선언 선언할 때 int 숫자 나머지는 String으로
//게터세터 만들기 alt shift s r
public class BookVO {
	private int b_no;
	private String b_name;
	private String b_author;
	private String b_publisher;
	private String b_publisher_year;
	private String b_isbn;
	private String b_call_number;
	private int b_rental_able;
	private String b_img;
	private String b_reg_date;
	private String b_mode_date;
	public int getB_no() {
		return b_no;
	}
	public void setB_no(int b_no) {
		this.b_no = b_no;
	}
	public String getB_name() {
		return b_name;
	}
	public void setB_name(String b_name) {
		this.b_name = b_name;
	}
	public String getB_author() {
		return b_author;
	}
	public void setB_author(String b_author) {
		this.b_author = b_author;
	}
	public String getB_publisher() {
		return b_publisher;
	}
	public void setB_publisher(String b_publisher) {
		this.b_publisher = b_publisher;
	}
	public String getB_publisher_year() {
		return b_publisher_year;
	}
	public void setB_publisher_year(String b_publisher_year) {
		this.b_publisher_year = b_publisher_year;
	}
	public String getB_isbn() {
		return b_isbn;
	}
	public void setB_isbn(String b_isbn) {
		this.b_isbn = b_isbn;
	}
	public String getB_call_number() {
		return b_call_number;
	}
	public void setB_call_number(String b_call_number) {
		this.b_call_number = b_call_number;
	}
	public int getB_rental_able() {
		return b_rental_able;
	}
	public void setB_rental_able(int b_rental_able) {
		this.b_rental_able = b_rental_able;
	}
	public String getB_img() {
		return b_img;
	}
	public void setB_img(String b_img) {
		this.b_img = b_img;
	}
	public String getB_reg_date() {
		return b_reg_date;
	}
	public void setB_reg_date(String b_reg_date) {
		this.b_reg_date = b_reg_date;
	}
	public String getB_mode_date() {
		return b_mode_date;
	}
	public void setB_mode_date(String b_mode_date) {
		this.b_mode_date = b_mode_date;
	}
	
	
}
