package com.kodnest.app.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.app.entities.Employee;
import com.kodnest.app.services.EmployeeServices;


@RestController
@RequestMapping("/employees")
public class EmployeeController {
   
	EmployeeServices employeeServices;

	public EmployeeController(EmployeeServices employeeServices) {
		super();
		this.employeeServices = employeeServices;
	}
	
	@PostMapping
	public Employee addEmployee(@RequestBody Employee employee) {
		return employeeServices.addEmployee(employee);
	}
	
	@GetMapping("/")
	public List<Employee> getAllEmployees() {
		return employeeServices.getAllEmoEmployees();
	}
	
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		return employeeServices.getEmployeeById(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable int id) {
		employeeServices.deleteById(id);
		return "Employee Deleted Successfully";
	}
	
	@PutMapping("/salary/{id}/{salary}")
	@ResponseBody
	public String updateEmployeeSalary(@PathVariable int id,@PathVariable int salary) {
		employeeServices.updateEmployeeSalary(id, salary);
		return "Employee salary updated successfully";
	}
	
	@PutMapping("/name/{id}/{name}")
	@ResponseBody
	public String updateEmployeeSalary(@PathVariable int id,@PathVariable String name) {
		employeeServices.updateEmployeeName(id, name);
		return "Employee name updated successfully";
	}
	
	@PutMapping("/email/{id}/{email}")
	@ResponseBody
	public String updateEmployeeEmail(@PathVariable int id,@PathVariable String email) {
		employeeServices.updateEmployeeEmail(id, email);
		return "Employee email updated successfully";
	}
	
	@PutMapping("/department/{id}/{department}")
	@ResponseBody
	public String updateEmployeeDepartString(@PathVariable int id,@PathVariable String department) {
		employeeServices.updateEmployeeDepartment(id, department);
		return "Employee department updated successfully";
	}
}
