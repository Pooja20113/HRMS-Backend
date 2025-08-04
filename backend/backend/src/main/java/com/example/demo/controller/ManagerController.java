package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Manager;
import com.example.demo.service.ManagerService;

@RestController
public class ManagerController {

	@Autowired
	private ManagerService managerService;

	@PostMapping("/manager")
	public Manager register(@RequestBody Manager manager) {
		return managerService.register(manager);
	}

	@PostMapping("/managerlogin")
	public String login(@RequestBody Manager manager) {
		return managerService.login(manager);
	}
}
