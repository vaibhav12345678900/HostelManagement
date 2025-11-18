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

import com.example.demo.DTO.FloorDto;
import com.example.demo.Service.FloorService;

@RestController
@RequestMapping("/floor")
public class FloorController {

	@Autowired
	FloorService service;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> addFloor(@RequestBody FloorDto dto){
		service.addFloor(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Floor created");
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<?> getFloor(@PathVariable int id){
		return ResponseEntity.ok(service.getFloor(id));
	}
}
