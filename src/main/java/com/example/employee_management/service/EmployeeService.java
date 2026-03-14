package com.example.employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.exception.EmployeeNotFoundException;
import com.example.employee_management.exception.GlobalExceptionHandler;
import com.example.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final GlobalExceptionHandler globalExceptionHandler;
	
	private final EmployeeRepository employeeRepository;
	
	public EmployeeService(EmployeeRepository employeeRepository, GlobalExceptionHandler globalExceptionHandler) {
		
		this.employeeRepository=employeeRepository;
		
		this.globalExceptionHandler = globalExceptionHandler;
	}


	public Employee addEmployee(Employee employee) {
		return employeeRepository.save(employee);
		
	}
	
	public List<Employee> getAllEmployees(){
		
		return employeeRepository.findAll();
	}		
	
	public Employee getEmployeeById(Long id) {
		
		return employeeRepository.findById(id).orElseThrow( ()-> new EmployeeNotFoundException("EmployeeNotFOundException :"+id) );
	}
	public void deleteEmployee(Long id) {
		 employeeRepository.deleteById(id);
		
	}
	
	public Employee updateEmployee(Long id,Employee employeeDetails) {
		
		
		Employee employee =employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee Not Found Exception :" +id));
		
		employee.setName(employeeDetails.getName());
		employee.setEmail(employeeDetails.getEmail());
		employee.setDepartment(employeeDetails.getDepartment());
		employee.setSalary(employeeDetails.getSalary());
		
		return employeeRepository.save(employee);
	}
	
	public List<Employee> getEmployeeFindByDepartment(String department){
		
		return employeeRepository.findByDepartment(department);
	}
	
}
