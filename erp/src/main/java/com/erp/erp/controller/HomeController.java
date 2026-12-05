package com.erp.erp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Map;


@RestController
@RequestMapping("/api")
public class HomeController {
    @GetMapping("/home")
    public Map<String, Object> home(){
        return Map.of(
            "Message", "Welcome to ERP System"
        );
    }

    @GetMapping("/emloyee")
    public Map<String, Object> employee(){
        return Map.of(
            "name", "Simanto"
        );
    }

    @GetMapping("/firm")
    public Map<String, Object> firm(){
        return Map.of(
            "Firm_Name", "Abhijit"
        );
    }
}