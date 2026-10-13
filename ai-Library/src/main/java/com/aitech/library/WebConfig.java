package com.aitech.library;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//		사용자일 때
@Configuration
public class WebConfig implements WebMvcConfigurer{
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(new LoginCheckInterceptor()).addPathPatterns(
				"/modifymember", "/modifymemberconfirm", "/rentalbook", "/rentalbooklist",
				"/returnbook");
		
		registry.addInterceptor(new AdminCheckInterceptor()).addPathPatterns(
				"/managementbook", "/registerbook", "/registerbookconfirm", "/modifybook",
				"/modifybookconfirm", "/deletebook");
	}
}
