package com.EmployeeServ;

import com.EmployeeRepo.AdminRepo;
import com.EmployeeRepo.EmployeeCrud;
import com.Entity.Admin;
import com.Entity.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
@Service
public class AdminService{
    AdminRepo adminRepo;
    EmployeeCrud employeeCrud;

    AdminService(AdminRepo adminRepo, EmployeeCrud employeeCrud){
        this.adminRepo=adminRepo;
        this.employeeCrud=employeeCrud;
    }

    public String AddAdmin(Admin admin) {
        // Basic null validation
        if (admin == null) {
            throw new IllegalArgumentException("Admin object cannot be null");
        }

        try {
            Admin savedAdmin = adminRepo.save(admin);

            if (savedAdmin != null) {
                return "Admin added successfully";
            }

            return "Unable to save admin";

        }catch (Exception e) {
            // Log exception in real projects
            throw new RuntimeException("Failed to add admin: " + e.getMessage(), e);
        }

    }

    public ArrayList<Employee> ShowAllEmp() {
        return (ArrayList<Employee>) employeeCrud.findAll();
    }
}
