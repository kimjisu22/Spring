package com.aitech.library;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
	
	@RequestMapping("/")
	public String home() {
		return "redirect:booklist";
	}
	
//	@RequestMapping("/loginmember")
//	public String loginMember() {
//		return "login_member"; //파일명은 하이픈 requestMapping에는 기호를 쓰지 않기
//	}
//	
//	@RequestMapping("/booklist")
//	public String bookList() {
//		return "book_list";
//	}
//	
//	@RequestMapping("/registerMember")
//	public String registerMember() {
//		return "register_member";
//	}
//	
//	@RequestMapping("/findPassword")
//	public String findPassword() {
//		return "find_password";
//	}
//	
//	@RequestMapping("/modifyMember")
//	public String modifyMember() {
//		return "modify_member";
//	}

}
