package com.aitech.cafe.order;

public class OrderVo {
	private int o_no;
	private String mn_name;
	private int mn_price;
	private int o_qty;
	private String o_req;
	private String o_reg_date;
	private int o_status;
	private String m_name;
	
	
	
	
	public String getM_name() {
		return m_name;
	}



	public void setM_name(String m_name) {
		this.m_name = m_name;
	}



	public int getO_no() {
		return o_no;
	}



	public void setO_no(int o_no) {
		this.o_no = o_no;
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



	public int getO_qty() {
		return o_qty;
	}



	public void setO_qty(int o_qty) {
		this.o_qty = o_qty;
	}



	public String getO_req() {
		return o_req;
	}



	public void setO_req(String o_req) {
		this.o_req = o_req;
	}



	public String getO_reg_date() {
		return o_reg_date;
	}



	public void setO_reg_date(String o_reg_date) {
		this.o_reg_date = o_reg_date;
	}



	public int getO_status() {
		return o_status;
	}



	public void setO_status(int o_status) {
		this.o_status = o_status;
	}
}
