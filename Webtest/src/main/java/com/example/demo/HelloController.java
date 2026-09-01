package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {
	
	//페이지 추가 후 jsp파일은 views에
	@RequestMapping("/hello")
	public String hello() {
		return "hello";
	}
	
	@RequestMapping("/about")
	public String about() {
		return "about";
	}
	
	@RequestMapping("/greet")
	public String greet(@RequestParam(value="name", defaultValue = "손님")
			String name, Model model) {
			model.addAttribute("name",name);
				return "greet";
			}
	
	@RequestMapping("/today")
	public String today(Model model) {
		model.addAttribute("title", "스프링 부트 입문");
		model.addAttribute("author", "홍길동");
		model.addAttribute("commit", "이번 학기 우리가 만들 것의 교과서");
		return "today";
	}
}
