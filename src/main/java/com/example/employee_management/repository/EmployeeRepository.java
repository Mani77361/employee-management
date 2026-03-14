package com.example.employee_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employee_management.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	List<Employee> findByDepartment(String department);
	
	

}
