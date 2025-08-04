package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService implements EmployeeServiceInterface {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public Employee register(Employee employee) {
		return employeeRepository.save(employee);
	}

	@Override
	public String login(Employee employee) {
		Optional<Employee> optionalUser = employeeRepository.findByEmailId(employee.getEmailId().trim());
		if (optionalUser.isPresent() && optionalUser.get().getPassword().equals(employee.getPassword().trim())) {
			return "Login Successful";
		} else {
			return "Invalid credentials";
		}
	}

	@Override
	public Optional<Employee> findByEmailId(String emailId) {
		return employeeRepository.findByEmailId(emailId);
	}
}
