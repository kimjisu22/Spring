package com.aitech.cafe.order;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aitech.cafe.member.MemberVo;
import com.aitech.cafe.menu.MenuDao;
import com.aitech.cafe.menu.MenuVo;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {
	private MenuDao menuDao;
	private OrderDao orderDao;

	public OrderController(MenuDao menuDao, OrderDao orderDao) {
		this.menuDao = menuDao;
		this.orderDao = orderDao;
	}
	
	
	@RequestMapping("/orderform")
	public String orderform(@RequestParam("mn_no") int mn_no, HttpSession session, Model model) {
		MemberVo loginMember = (MemberVo) session.getAttribute("loginMember");
		if(loginMember == null) {
			return "redirect:/menulist";
		}
		
		// orderform?mn_no=999 -> 잘못된 메뉴 번호
		MenuVo menu = menuDao.getDetailMenu(mn_no);
		if (menu == null) {
			return "redirect:/menulist";
		}
		
		//품절 메뉴 주소창 접근 차단
		if (menu.getMn_sale() != 1) {
			return "redirect:/menulist";
		}
		model.addAttribute("menu", menu);
		return "order/order_form";
	}
	
	@RequestMapping("/orderconfirm")
	public String orderconfirm(@RequestParam("mn_no") int mn_no, 
			@RequestParam("m_no") int m_no, @RequestParam("o_qty") int o_qty,
			@RequestParam("o_req") String o_req, HttpSession session) {
		MemberVo loginMember = (MemberVo) session.getAttribute("loginMember");
		if(loginMember == null) {
			return "redirect:/menulist";
		}
		MenuVo menu = menuDao.getDetailMenu(mn_no);
		if(menu == null) {
			return "redirect:/menulist";
		}
		
		if(menu.getMn_sale() != 1) {
			return "redirect:/menulist";
		}
		
		if(o_qty <1 || o_qty > 9) {
			return "redirect:/orderform?mn_no=" + mn_no;
		}
		orderDao.insertOrder(mn_no, loginMember.getM_no(), o_qty, o_req);
		return "redirect:/myorders";
	}
	
	
	@RequestMapping("/myorders")
	public String myorders(HttpSession session, Model model) {
		MemberVo loginMember = (MemberVo) session.getAttribute("loginMember");
		if(loginMember == null) {
			return "redirect:/menulist";
		}
		
		
		model.addAttribute("orders", orderDao.getMyOrders(loginMember.getM_no()));
		return "order/my_orders";
	}
	
	// 주문 취소
	@RequestMapping("/cancelorder")
	public String cancelorder(@RequestParam("o_no") int o_no, HttpSession session) {
		MemberVo loginMember = (MemberVo) session.getAttribute("loginMember");
		if(loginMember == null) {
			return "redirect:/menulist";
		}
		
		Integer owner = orderDao.getOrderOwner(o_no);
		if(owner == null) {
			return "redirect:/myorders";
		}
		
		if(owner != loginMember.getM_no()) {
			return "redirect:/myorders";
		}
		
		Integer status = orderDao.getOrderStatus(o_no);
		if(status != 1) {
			return "redirect:myorders";
		}
		
		orderDao.cancelOrder(o_no);
		return "redirect:/myorders";
	}
	
	//주문현황판 상태전이
	
	@RequestMapping("/orderboard")
	public String orderboard(Model model) {
		model.addAttribute("orders", orderDao.getAllOrders());
		return "admin/order_board";
	}
	
	@RequestMapping("/startorder")
	public String startorder(@RequestParam("o_no") int o_no) {
		Integer status = orderDao.getOrderStatus(o_no);
		if (status != null && status == 1) {
			orderDao.updateOrderSatus(o_no, 2);
		}
		return "redirect:/orderboard";
	}
	
	@RequestMapping("/completeorder")
	public String completeorder(@RequestParam("o_no") int o_no) {
		Integer status = orderDao.getOrderStatus(o_no);
		if (status != null && status == 2) {
			orderDao.updateOrderSatus(o_no, 3);
		}
		return "redirect:/orderboard";
		}
	}


