package com.rex.employment_system.controller;

import java.time.Month;
import java.time.YearMonth;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rex.employment_system.model.CompensationDetail;
import com.rex.employment_system.model.Employee;
import com.rex.employment_system.service.implementation.EmployeeService;


@Controller
public class CompensationController {
    private EmployeeService employeeService;

    public CompensationController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("add-compensation")
    public String getAddNewCompensation(ModelMap model, @RequestParam int id) {
        Employee employee = employeeService.getSpecificEmployeeById(id);
        CompensationDetail compensationDetail = new CompensationDetail(0, "", 0, "", YearMonth.now(), employee);
        model.addAttribute(compensationDetail);
        return new String();
    }
    
}
