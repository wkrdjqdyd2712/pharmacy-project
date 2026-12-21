package com.my.pharmacy_back.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PharmacyController {
    // ssr : Server side Rendering
    @GetMapping("/ssr")
    public String mainForm(){
        return "main";
    }
}
