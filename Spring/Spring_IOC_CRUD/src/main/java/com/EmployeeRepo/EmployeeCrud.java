package com.EmployeeRepo;

import com.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeCrud extends JpaRepository<Employee,Long> {

}
