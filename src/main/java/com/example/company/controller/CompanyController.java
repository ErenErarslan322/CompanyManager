package com.example.company.controller;

import com.example.company.entity.Department;
import com.example.company.entity.Employee;
import com.example.company.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("departments", companyService.getAllDepartments());
        return "index"; 
    }

    
    @PostMapping("/saveDepartment")
    public String saveDepartment(@ModelAttribute Department department) {
        companyService.saveDepartment(department);
        return "redirect:/";
    }

   
    @GetMapping("/department/{deptId}") 
    public String viewDepartment(@PathVariable Long deptId, Model model) { 
        
        
        Department dept = companyService.getAllDepartments().stream()
                .filter(d -> d.getId().equals(deptId)).findFirst().orElse(null);
        
        if (dept == null) {
            return "redirect:/";
        }
        
        model.addAttribute("department", dept);
        model.addAttribute("newEmployee", new Employee());
        return "department_details";
    }
    
    @PostMapping("/department/{deptId}/addEmployee") 
    public String addEmployee(@PathVariable Long deptId, @ModelAttribute Employee employee) { 
        
        companyService.addEmployeeToDepartment(deptId, employee); 
        return "redirect:/department/" + deptId;
    }
}