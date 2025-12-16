package com.jsp.dev_Model.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class dev_controller {

	@GetMapping("/dev")
	public ModelAndView getDeveloper() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("name", "RAM");
		mav.addObject("skill", "java");
		mav.addObject("salary", 50000);
		mav.setViewName("dev");
		return mav;
	}
}
