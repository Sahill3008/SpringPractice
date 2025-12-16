package com.jsp.formviewControllerStudentCRUD.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.jsp.formviewControllerStudentCRUD.entity.Student;
import com.jsp.formviewControllerStudentCRUD.repository.StudentRepository;

@Controller
public class StudentController {

	@Autowired
	private StudentRepository repo;

	@GetMapping("/")
	public String root() {
		return "redirect:/home";
	}

	@GetMapping("/home")
	public String home(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "id") String sortBy,
			Model model) {

		Pageable pageable = PageRequest.of(page, 3, Sort.by(sortBy));
		Page<Student> studentPage = repo.findAll(pageable);

		model.addAttribute("students", studentPage.getContent());
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", studentPage.getTotalPages());
		model.addAttribute("sortBy", sortBy);

		return "home";
	}

	@GetMapping("/add")
	public String addPage() {
		return "add";
	}

	@PostMapping("/save")
	public String save(@RequestParam int id, @RequestParam String name, @RequestParam int age) {

		repo.save(new Student(id, name, age));
		return "redirect:/home";
	}

	@GetMapping("/edit")
	public String edit(@RequestParam int id, Model model) {
		model.addAttribute("student", repo.findById(id).orElse(null));
		return "update";
	}

	@PostMapping("/update")
	public String update(@RequestParam int id, @RequestParam String name, @RequestParam int age) {

		repo.save(new Student(id, name, age));
		return "redirect:/home";
	}

	@GetMapping("/delete")
	public String delete(@RequestParam int id) {
		repo.deleteById(id);
		return "redirect:/home";
	}
}
