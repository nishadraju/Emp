package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;

	@PostMapping("employee")
	String addEmployee(@RequestBody Employee e) {
		employeeService.saveEmployee(e);

		return "employee added";

	}

	@DeleteMapping("employee/{id}")
	String deleteEmployee(@PathVariable int id) {
		employeeService.deleteEmployee(id);
		return "employee deleted";

	}

	@GetMapping("employee/{id}")
	Employee getEmployee(@PathVariable int id) {
		Employee e = employeeService.getEmployee(id);
		return e;

	}

}
