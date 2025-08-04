package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@PostMapping("/emp")
	public Employee register(@RequestBody Employee employee) {
		return employeeService.register(employee);
	}

	@PostMapping("/employeelogin")
	public String login(@RequestBody Employee employee) {
		return employeeService.login(employee);
	}
}
