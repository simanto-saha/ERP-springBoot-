package com.erp.erp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @GetMapping("/employee")
    public String employee() {
        return "forward:/employee.html";
    }

    @GetMapping("/firm")
    public String firm(){
        return "forward:/firm.html";
    }
}