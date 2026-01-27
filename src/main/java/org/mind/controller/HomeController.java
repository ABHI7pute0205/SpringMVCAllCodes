package org.mind.controller;

import org.mind.model.RegisterModel;
import org.mind.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
// He class web request handle karto”
@Controller
public class HomeController {

    @Autowired
    private RegisterService registerService;

    @RequestMapping("/")
    public String homePage() {
        return "index";
    }

    /*register btn var ti click kel ka ti request home controller kad yeti and then 
     * homeController madhe register ch page find kel jat sapdl jat and tya page var ti move 
     * hoto -  form submit kela ka again move go to HomeController (POST) data send kara y cha
     * and eithu service class call hoto and service madhun repository and repo madhun 
     * JdbcTemplate and using this store in DB
     * */
    
//    link click kelya var
//	  ➡️ register.jsp
    @RequestMapping("/reg")
    public String registerPage() {
        return "register";
    }
//  then form madhla data model class kad move kela jato store kela jato 
    @PostMapping("/save")   // POST request handle karto
    public String acceptData(RegisterModel request, Model model) {

        registerService.add(request);

        model.addAttribute("r", request); 
        return "Welcome";
    }
}