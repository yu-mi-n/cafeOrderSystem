package com.example.cafeordersystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("siteName", "My Cafe Online");
        model.addAttribute("message", "オンラインカフェへようこそ");

        return "index";
    }
}
