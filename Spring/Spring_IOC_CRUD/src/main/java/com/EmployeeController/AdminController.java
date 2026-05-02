package com.EmployeeController;

import com.EmployeeServ.AdminService;
import com.Entity.Admin;
import com.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/admin")
public class AdminController {
//    @Autowired
    AdminService adminService;

    AdminController(AdminService adminService){
        this.adminService=adminService;
    }
    @GetMapping("/addAdmin")
    public String LoginAdmin(@RequestBody Admin admin){
        return adminService.AddAdmin(admin);
    }

    @GetMapping("/getAllemp")
    public ArrayList<Employee> getAllEmp(){
        return adminService.ShowAllEmp();
    }
}
