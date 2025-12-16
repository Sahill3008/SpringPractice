package com.jsp.formviewControllerStudentModel.controller;

import com.jsp.formviewControllerStudentModel.FormviewControllerStudentModelApplication;
import com.jsp.formviewControllerStudentModel.entity.Tester;

import org.springframework.ui.Model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TesterController {

	private final FormviewControllerStudentModelApplication formviewControllerStudentModelApplication;

	TesterController(FormviewControllerStudentModelApplication formviewControllerStudentModelApplication) {
		this.formviewControllerStudentModelApplication = formviewControllerStudentModelApplication;
	}

	@GetMapping("/fetch")
	public String show() {
		return "tester";
	}

	@PostMapping("/send")
	public String saveData(@ModelAttribute Tester tester, Model model) {

		System.out.println(tester);
		model.addAttribute("t", tester);

		return "display";

	}
}
