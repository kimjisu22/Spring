package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookController {
	@RequestMapping("/intro")
	String Intro() {
		return "intro";
	}
	
	@RequestMapping("/todayBook")
	String Book(Model model) {
		model.addAttribute("title","어린왕자");
		model.addAttribute("author", "생택쥐페리");
		model.addAttribute("comment", "어른이 되어 다시 읽는 책");
		return "todayBook";
	}
	
	@RequestMapping("/review")
	String Review(@RequestParam(value = "star", defaultValue = "0") String star, Model model) {
		model.addAttribute("star", star);
		return "review";
	}
	
}
