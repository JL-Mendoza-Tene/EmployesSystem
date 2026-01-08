package com.rex.employment_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.rex.employment_system.model.Employee;

public interface EmployeeRepository extends  JpaRepository<Employee, Integer>, JpaSpecificationExecutor<Employee>{
    
}
