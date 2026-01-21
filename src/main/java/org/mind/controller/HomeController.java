package org.mind.controller;

import java.util.Map;

import org.mind.model.RegisterModel;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HomeController {

    @GetMapping("/")
    public String homePage() {
        return "index";
    }

    @GetMapping("/reg")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/save")
    public String acceptData(RegisterModel request, Map<String,RegisterModel> map) {

        map.put("r", request);

        return "Welcome";
    }
}
