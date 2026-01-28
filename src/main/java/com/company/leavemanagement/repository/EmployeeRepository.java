package com.company.leavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.leavemanagement.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
