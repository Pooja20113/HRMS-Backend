package com.example.demo.service;

import java.util.Optional;

import com.example.demo.entity.Manager;

public interface ManagerServiceInterface {
	public Manager register(Manager manager);

	public String login(Manager manager);

	public Optional<Manager> findByEmailId(String emailId);
}
