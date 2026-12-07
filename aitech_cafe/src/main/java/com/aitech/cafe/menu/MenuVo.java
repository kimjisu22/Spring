package com.aitech.cafe.menu;

// .
public class MenuVo {
	private int mn_no; // 메뉴번호
	private String mn_name; // 메뉴명
	private int mn_price; // 가격(원)
	private String mn_desc; // 설명
	private String mn_img; //이미지
	private int mn_sale; //판매중 품절
	public int getMn_no() {
		return mn_no;
	}
	public void setMn_no(int mn_no) {
		this.mn_no = mn_no;
	}
	public String getMn_name() {
		return mn_name;
	}
	public void setMn_name(String mn_name) {
		this.mn_name = mn_name;
	}
	public int getMn_price() {
		return mn_price;
	}
	public void setMn_price(int mn_price) {
		this.mn_price = mn_price;
	}
	public String getMn_desc() {
		return mn_desc;
	}
	public void setMn_desc(String mn_desc) {
		this.mn_desc = mn_desc;
	}
	public String getMn_img() {
		return mn_img;
	}
	public void setMn_img(String mn_img) {
		this.mn_img = mn_img;
	}
	public int getMn_sale() {
		return mn_sale;
	}
	public void setMn_sale(int mn_sale) {
		this.mn_sale = mn_sale;
	}
	
}
