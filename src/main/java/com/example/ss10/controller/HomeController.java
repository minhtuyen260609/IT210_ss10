package com.example.ss10.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String redirectToGadgets() {
        return "redirect:/gadgets";
    }
}
