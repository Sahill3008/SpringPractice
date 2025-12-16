package com.jsp.formviewController.model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class empController {
	
	@GetMapping("/load")
	public String loadPage() {
		return "empform";
	}
	
	@PostMapping("/save")
	public String saveData( @RequestParam int id, @RequestParam String name, @RequestParam double salary) {
		Employee emp = new Employee(id, name, salary);
		System.out.println(emp);
		return "empform";
	}

}
