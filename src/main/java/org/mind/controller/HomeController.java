package org.mind.controller;

import java.util.Map;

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
    public String acceptData(HttpServletRequest request, Map<String,String> map) {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String contact = request.getParameter("contact");

        map.put("n", name);
        map.put("e", email);
        map.put("c", contact);

        return "Welcome";
    }
}
