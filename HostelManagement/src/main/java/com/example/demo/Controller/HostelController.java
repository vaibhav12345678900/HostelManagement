package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Hostel;
import com.example.demo.Service.HostelService;

@RestController
@RequestMapping("/hostel")
public class HostelController {

	@Autowired
	HostelService service;
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@PostMapping
	public ResponseEntity<?> addHostel(@RequestBody Hostel hostel){
		service.addHostel(hostel);
		return ResponseEntity.status(HttpStatus.CREATED).body("Hostel created successfully");
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','USER','SUPERADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<?> getHostel(@PathVariable int id){
		return ResponseEntity.ok(service.getHostel(id));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','USER','SUPERADMIN')")
	@GetMapping("/all")
	public ResponseEntity<?> getAllHostels(){
		return ResponseEntity.ok(service.getAllHostels());
	}
}
