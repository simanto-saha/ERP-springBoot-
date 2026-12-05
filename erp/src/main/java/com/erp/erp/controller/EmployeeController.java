package com.erp.erp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @PostMapping("/add")
    public Map<String, Object> addEmployee(
        @RequestBody Map<String, Object> employee
    ){
        return Map.of(
            "success", true,
            "message", "Employee added successfully",
            "employee", employee
        );
    }

    
}
