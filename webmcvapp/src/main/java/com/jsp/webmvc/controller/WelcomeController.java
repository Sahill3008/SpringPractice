package com.jsp.webmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class WelcomeController {
	@GetMapping("/read")
	
	public String greet(HttpServletRequest request) {
		request.setAttribute("user", "Postgres");
		return "message";
	}
}
