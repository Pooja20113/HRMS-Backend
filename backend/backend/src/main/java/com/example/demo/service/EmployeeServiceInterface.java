package com.example.demo.service;

import java.util.Optional;

import com.example.demo.entity.Employee;

public interface EmployeeServiceInterface {

	public Employee register(Employee employee);

	public String login(Employee employee);

	public Optional<Employee> findByEmailId(String emailId);

}
