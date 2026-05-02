package com.EmployeeController;

import com.EmployeeRepo.EmployeeCrud;
import com.EmployeeServ.EmployeeCrudS;
import com.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/com.emp")
public class EmployeeController {
    EmployeeCrudS employeeCruds;

//    final AuthenticationManager authenticationManager;
//    EmployeeController(EmployeeCrudS employeeCruds, AuthenticationManager authenticationManager){
//        this.employeeCruds=employeeCruds;
//        this.authenticationManager = authenticationManager;
//    }
//
//
//    @PostMapping("/add-emp")
//    public String Addemployee(@RequestBody Employee employee){
//        return employeeCruds.addEmp(employee);
//    }
//
//    @GetMapping("show-emp")
//    public Employee ShowEmp(){
//        return employeeCruds.ShowEmp();
//    }
//
//    @PostMapping
//    public  void Login(@RequestBody Employee employee){
//        try{
//            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(employee.getName(),employee.getId()));
//        } catch (Exception e) {
//            System.out.println(e);
//        }
//    }
}
