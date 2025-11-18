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

import com.example.demo.DTO.BuildingDto;
import com.example.demo.Service.BuildingService;

@RestController
@RequestMapping("/building")
public class BuidlingController {

	@Autowired
	BuildingService service;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> addBuilding(@RequestBody BuildingDto dto){
		service.addBuilding(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Building created");
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<?> getBuilding(@PathVariable int id){
		return ResponseEntity.ok(service.getBuilding(id));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@GetMapping("/all")
	public ResponseEntity<?> getAllBuildings(){
		return ResponseEntity.ok(service.getAllBuildings());
	}
}
