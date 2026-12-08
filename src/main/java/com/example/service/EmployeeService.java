package com.example.service;

import com.example.entity.Employee;

public interface EmployeeService {

	void saveEmployee(Employee e);

	void deleteEmployee(int id);

	Employee getEmployee(int id);
}
