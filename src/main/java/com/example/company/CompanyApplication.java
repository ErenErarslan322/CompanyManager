package com.example.company;

import com.example.company.entity.Department;
import com.example.company.entity.Employee;
import com.example.company.repository.DepartmentRepository;
import com.example.company.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class CompanyApplication {

    public static void main(String[] args) {
        SpringApplication.run(CompanyApplication.class, args);
    }

    
    @Bean
    public CommandLineRunner demoData(DepartmentRepository deptRepo, EmployeeRepository empRepo) {
        return args -> {
            
            empRepo.deleteAll();
            deptRepo.deleteAll();

            
            Department itDept = new Department("IT Departmanı", "Bina A");
            deptRepo.save(itDept);

            
            Employee emp1 = new Employee("Eren Erarslan", "eren@aydin.com", itDept);
            Employee emp2 = new Employee("Seyma Karakaya", "seyma@aydin.com", itDept);
            
            empRepo.saveAll(Arrays.asList(emp1, emp2));

            System.out.println("--- ÖRNEK VERİLER VERİTABANINA YÜKLENDİ ---");
        };
    }
}