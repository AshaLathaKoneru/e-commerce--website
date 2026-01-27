package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.users;
import com.example.demo.services.usersservice;

@RestController
@RequestMapping("/api/v1")
public class userscontroller {
	@Autowired
	usersservice service;

	@PostMapping("/login")
	public String adduser(@RequestBody users l) {
		return service.adduser(l);
	}

	@DeleteMapping("/login/{email}")
	public String deleteuser(@PathVariable String email) {
		return service.deleteuser(email);
	}

	@PutMapping("/updatelogin/{email}")
	public String updateuser(@RequestBody users l, @PathVariable String email) {
		return service.updateuser(l, email);
	}

	@GetMapping("/logins/{email}")
	public users getbyemail(@PathVariable String email) {
		return service.getbyemail(email);
	}

	@GetMapping("/logins")
	public List<users> getallusers() {
		return service.getallusers();
	}
}
