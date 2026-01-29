package com.kodnest.app.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kodnest.app.entities.Employee;
import com.kodnest.app.repo.EmployeeRepo;

@Service
public class EmployeeServices {
    
	EmployeeRepo employeeRepo;
	
	public EmployeeServices(EmployeeRepo employeeRepo) {
		super();
		this.employeeRepo = employeeRepo;
	}

    
	public Employee addEmployee(Employee employee) {
		return employeeRepo.save(employee);
	}
	
	public List<Employee> getAllEmoEmployees() {
		return employeeRepo.findAll();
	}
	
	public Employee getEmployeeById(int id) {
		return employeeRepo.findById(id).orElse(null);
	}
	
	public void deleteById(int id) {
		employeeRepo.deleteById(id);
	}
	
	public void updateEmployeeSalary(int id, int salary) {
		Employee employee = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		employee.setSalary(salary);
		employeeRepo.save(employee);
	}
	
	public void updateEmployeeName(int id, String name) {
		Employee employee = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		employee.setName(name);
		employeeRepo.save(employee);
	}
	
	public void updateEmployeeEmail(int id, String email) {
		Employee employee = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		employee.setEmail(email);
		employeeRepo.save(employee);
	}
	
	public void updateEmployeeDepartment(int id, String department) {
		Employee employee = employeeRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		employee.setDepartment(department);
		employeeRepo.save(employee);
	}
}
