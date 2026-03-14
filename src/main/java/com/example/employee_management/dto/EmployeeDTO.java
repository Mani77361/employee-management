package com.example.employee_management.dto;

import org.hibernate.validator.constraints.NotBlank;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class EmployeeDTO {
	@NotBlank(message = "NAME CANNOT BE EMPTY")
	private String name;
	@Email(message = "INVALID EMAIL")
	private String email;
	@NotBlank(message = "DEPARTMENT CANNOT BE EMPTY")
	private String department;
	@Positive(message = "salary must be positive")
	private double salary;
	
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name=name;
	}
	public String getemail() {
		return email;
	}
	public void setemail(String email) {
		this.email=email;
	}
	public String getdepartment() {
		return department;
	}
	public void setdepartment(String department) {
		
		this.department=department;
	}
	public double getsalary() {
		return salary;
	}
	public void setsalary(double salary){
		this.salary=salary;
	}

}
