package com.example.employee_management.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_management.dto.EmployeeDTO;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/employees")
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService=employeeService;
		
	}
	@PostMapping
	public Employee addEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
		
		return employeeService.addEmployee(employeeDTO);
	}
	
	@GetMapping
	public List<Employee> getAllEmployees(){
		
		return employeeService.getAllEmployees();
	}
	
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
		return employeeService.getEmployeeById(id);
		
	}
	@DeleteMapping("/{id}")
	public void deleteEmployee(@PathVariable Long id) {
		
		employeeService.deleteEmployee(id);
	}
	@PutMapping("/{id}")
	public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee employee) {
		
		return employeeService.updateEmployee(id, employee);
	}
	@GetMapping("/Department/name")
	public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable String name){
		
		List<Employee> employees=employeeService.getEmployeeFindByDepartment(name);
		return ResponseEntity.ok(employees);
	}
	
	@GetMapping("/page")
	public Page<Employee> getEmployeeByPagination(Pageable pageable){
		return employeeService.getEmployees(pageable);
		
	} 

}
