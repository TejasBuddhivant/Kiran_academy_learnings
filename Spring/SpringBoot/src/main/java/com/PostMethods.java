package com;

import com.Database.EmployeeDB;
import com.Entity.Employee;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Component
    @RestController
    @RequestMapping("post-commands")

public class PostMethods {

            static int no=0;
        @PostMapping("/form/{num1}/{num2}")
        public String Addition(@PathVariable int num1, @PathVariable int num2){
            System.out.println(this.no++);
            return "Addition :"+(num1+num2);
        }


        @GetMapping("get-all-employee")
    public ArrayList<Employee> GetAllEmp(){
            return EmployeeDB.GiveEmployeeList();
        }

        @PostMapping("get-one-employee/{empID}")
    public ArrayList<Employee> GetEmployee(@PathVariable int empID){
            ArrayList<Employee>list=EmployeeDB.GiveEmployeeList();
           for (Employee e: list){
               if (e.getEmpID()==empID){
            return list;
               }
           }
           return null;
        }
    }

