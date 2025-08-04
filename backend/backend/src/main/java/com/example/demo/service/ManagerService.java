package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Manager;
import com.example.demo.repository.ManagerRepository;

@Service
public class ManagerService implements ManagerServiceInterface {

	@Autowired
	private ManagerRepository managerRepository;

	@Override
	public Manager register(Manager manager) {
		return managerRepository.save(manager);
	}

	@Override
	public String login(Manager manager) {
		Optional<Manager> optionalUser = managerRepository.findByEmailId(manager.getEmailId().trim());
		if (optionalUser.isPresent() && optionalUser.get().getPassword().equals(manager.getPassword().trim())) {
			return "Login Successful";
		} else {
			return "Invalid credentials";
		}
	}

	@Override
	public Optional<Manager> findByEmailId(String emailId) {
		return managerRepository.findByEmailId(emailId);
	}
}
