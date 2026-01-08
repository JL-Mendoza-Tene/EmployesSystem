package com.rex.employment_system.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.rex.employment_system.model.Employee;
import com.rex.employment_system.model.dto.SearchEmployeeDTO;
import com.rex.employment_system.service.implementation.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
     
    @GetMapping("add-employee")
    public String goToNewEmployee(ModelMap model) {
        Employee employee = new Employee(0, "", "", "", null, "");
        model.addAttribute("employee", employee);
        return "employee";
    }

    @PostMapping("add-employee")
    public String createNewEmployee(@Valid Employee employee, 
                                    BindingResult result,
                                    RedirectAttributes redirect,
                                    ModelMap model) {

        if(result.hasErrors()){
            return "employee";
        }
        if(employeeService.addNewEmployee(employee)){
            redirect.addFlashAttribute("success", "Employee added successfully");
            return  "redirect:/add-employee";
        }
        model.addAttribute("unsuccess", "You cannot add this employee, already in database");
        return "employee";
    }

    
    @GetMapping("list-employees")
    public String getAllEmployees(ModelMap model) {
        List<Employee> employees = employeeService.getAllEmployees();
        model.put("employees", employees);
        SearchEmployeeDTO dto = new SearchEmployeeDTO("", "", "");
        model.addAttribute("searchEmployeeDTO", dto);
        return "list-employees";
    }

    
    
    @PostMapping("list-employees")
    public String getEmployeesWithSpecificData(
            @Valid SearchEmployeeDTO searchEmployeeDTO,
            BindingResult result,
            ModelMap model,
            RedirectAttributes redirect) {

        if (result.hasErrors()) {
            List<Employee> employees = employeeService.getAllEmployees();
            model.addAttribute("employees", employees);
            return "list-employees";
        }

        List<Employee> employees = employeeService.getSpecificEmployees(searchEmployeeDTO);
        if(employees.isEmpty()){
            model.addAttribute("unsuccess", "0 results found");
        }
        model.addAttribute("employees", employees);
        return "list-employees";
    }

    @GetMapping("update-employee")
    public String updateEmployeeById(@RequestParam int id, 
                                ModelMap model) {
        model.addAttribute("employee", employeeService.getSpecificEmployeeById(id));
        return "employee-edit";
    }
    
    @PostMapping("update-employee")
    public String saveUpdatedEmployee(@Valid Employee employee, 
                                      BindingResult result, 
                                      ModelMap model) {
        if(result.hasErrors()){
            return "employee-edit";
        }
        if(employeeService.updateEmployee(employee)){
            model.addAttribute("success", "Employee updated successfuly");
        }else{
            model.addAttribute("unsuccess", "You cannot edit this employee with this info, another employee exists with it");
        }
        return "employee-edit";
      
    }
    
    
}
