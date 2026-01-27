package org.mind.controller;

import org.mind.model.RegisterModel;
import org.mind.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @Autowired
    private RegisterService registerService;

    @RequestMapping("/")
    public String homePage() {
        return "index";
    }

    @RequestMapping("/reg")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/save")   // 🔴 FIX (was /add)
    public String acceptData(RegisterModel request, Model model) {

        registerService.add(request);

        model.addAttribute("r", request); // 🔴 ADDED
        return "Welcome";
    }
}