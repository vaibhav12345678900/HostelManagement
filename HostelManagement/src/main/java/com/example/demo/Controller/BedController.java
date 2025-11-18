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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.BedDto;
import com.example.demo.Service.BedService;

@RestController
@RequestMapping("/bed")
public class BedController {

	@Autowired
	BedService service;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> addBed(@RequestBody BedDto dto){
		service.addBed(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Bed added");
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<?> getBed(@PathVariable int id){
		return ResponseEntity.ok(service.getBed(id));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@GetMapping("/all")
	public ResponseEntity<?> getBed(){
		return ResponseEntity.ok(service.getAllBeds());
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','USER','SUPERADMIN')")
	@GetMapping("/availablebeds")
	public ResponseEntity<?> getVacantBeds(@RequestParam("status") String status,
			@RequestParam("sharing") int sharing,@RequestParam("hostelId") int hostelId){
		
		return ResponseEntity.ok(service.getVacantBed(status, sharing, hostelId));
	}
}
