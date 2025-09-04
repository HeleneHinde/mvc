package fr.wijin.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TestController {

    @GetMapping(path="/test")
    public String test(Model model){
        model.addAttribute("status", "connecté");
        return "test";
    }
}
