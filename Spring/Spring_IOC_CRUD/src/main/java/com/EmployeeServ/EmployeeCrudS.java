package com.EmployeeServ;

import com.EmployeeRepo.EmployeeCrud;
import com.Entity.Employee;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

public class EmployeeCrudS {

    private final EmployeeCrud employeeCrud;

    public EmployeeCrudS(EmployeeCrud employeeCrud) {
        this.employeeCrud = employeeCrud;
    }
   public String addEmp(Employee employee){
       Employee employee1 = employeeCrud.save(employee);
       if (employee1.getId()>0)
           return "Employee Added SuccessFully ID"+employee1.getId();
       else
           return "Employee Not Addedd";
    }

    public  Employee ShowEmp(){
        long id=1;
        Optional<Employee> emp = employeeCrud.findById(id);
        if(emp.isPresent())
        return emp.get();
        else
            return null;
    }
}
