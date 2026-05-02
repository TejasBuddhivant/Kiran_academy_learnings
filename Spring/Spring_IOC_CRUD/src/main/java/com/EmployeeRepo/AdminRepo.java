package com.EmployeeRepo;

import com.Entity.Admin;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface AdminRepo extends JpaRepository<Admin,Long> {
//     String AddAdmin(Admin admin);
}
