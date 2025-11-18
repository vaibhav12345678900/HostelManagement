package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.MyUserInfo;
import com.example.demo.Service.RegisterUserService;

@RestController
public class RegisterUserController {

	@Autowired
	RegisterUserService service;
	
	@PreAuthorize("permitAll()")
	@PostMapping("/register")
	public ResponseEntity<?> registerNormalUsers(@RequestBody MyUserInfo info){
		service.registerNormalUsers(info);
		return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@GetMapping("/users")
	public ResponseEntity<?> getAllUsers(){
		return ResponseEntity.ok(service.getAllRegisteredUsers());
	}
}
