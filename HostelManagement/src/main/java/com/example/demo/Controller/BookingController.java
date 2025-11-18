package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.BookingDto;
import com.example.demo.Service.BookingService;

@RestController
public class BookingController {

	@Autowired
	BookingService service;
	
	@PreAuthorize("isAuthenticated() and hasRole('USER')")
	@PostMapping("/booking")
	public ResponseEntity<?> initiateBooking(@RequestBody BookingDto dto){
		service.addBooking(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Booking created");
	}
	
	@PreAuthorize("hasAnyRole('USER','ADMIN','SUPERADMIN')")
	@GetMapping("/booking/{id}")
	public ResponseEntity<?> getBooking(@PathVariable int id){
		return ResponseEntity.ok(service.getBooking(id));
	}
}
