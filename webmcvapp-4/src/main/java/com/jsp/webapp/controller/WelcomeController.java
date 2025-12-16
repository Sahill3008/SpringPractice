package com.jsp.webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WelcomeController {

    @GetMapping("/person")
    public String getPerson(Model m) {
        m.addAttribute("user", "sahil");
        return "person";
    }
}
