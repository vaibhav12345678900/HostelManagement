package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Admin;
import com.example.demo.Service.RegisterAdmin;

@RestController
public class AdminController {

	@Autowired
	RegisterAdmin service;
	
	@PreAuthorize("hasRole('SUPERADMIN')")
	@PostMapping("/register/admin")
	public ResponseEntity<?> registerAdmin(@RequestBody Admin admin){
		service.registerAdmin(admin);
		return ResponseEntity.status(HttpStatus.CREATED).body("Admin registered successfully");
	}
	
	@PreAuthorize("hasRole('SUPERADMIN')")
	@GetMapping("/admins")
	public ResponseEntity<?> getAllAdmins(){
		return ResponseEntity.ok(service.getAllAdmin());
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@GetMapping("/admindashboard")
	public ResponseEntity<?> getAdminDashBoard(){
		return ResponseEntity.ok("Admin Dashboard goes here....");
	}
}
