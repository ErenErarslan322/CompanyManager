package com.example.company.service;

import com.example.company.entity.Department;
import com.example.company.entity.Employee;
import com.example.company.repository.DepartmentRepository;
import com.example.company.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private EmployeeRepository employeeRepository;

    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Employee addEmployeeToDepartment(Long departmentId, Employee employee) {
        Department dept = departmentRepository.findById(departmentId).orElse(null);
        if (dept != null) {
            employee.setDepartment(dept);
            return employeeRepository.save(employee);
        }
        return null;
    }
}