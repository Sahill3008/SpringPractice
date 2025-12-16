package com.jsp.formviewControllerStudent.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.jsp.formviewControllerStudent.FormviewControllerStudentApplication;
import com.jsp.formviewControllerStudent.entity.Student;

@Controller
public class Stucontroller {

    private final FormviewControllerStudentApplication formviewControllerStudentApplication;

    Stucontroller(FormviewControllerStudentApplication formviewControllerStudentApplication) {
        this.formviewControllerStudentApplication = formviewControllerStudentApplication;
    }
	
	@GetMapping("/stu")
	public String init() {
		return "stuform";
	}
	
	@PostMapping("/store")
	public String loadData(@RequestParam("i") int id,@RequestParam("n") String name,@RequestParam("a") int age,@RequestParam("g") String gender) {
		Student s = new Student(id, name, age, gender);
		System.out.println(s);
		return "stuform";
		
	}

}
