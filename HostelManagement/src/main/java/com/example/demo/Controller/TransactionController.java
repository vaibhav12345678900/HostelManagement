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

import com.example.demo.DTO.TransactionDto;
import com.example.demo.Service.TransactionService;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

	@Autowired
	TransactionService service;
	
	@PreAuthorize("isAuthenticated() and hasRole('USER')")
	@PostMapping()
	public ResponseEntity<?> initiateTransaction(@RequestBody TransactionDto dto){
		service.initiateTransaction(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Transaction completed");
	}
	
	@PreAuthorize("hasAnyRole('USER','ADMIN','SUPERADMIN')")
	@GetMapping("/{id}")
	public ResponseEntity<?> getTransaction(@PathVariable int id){
		return ResponseEntity.ok(service.getTransaction(id));
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
	@GetMapping("/all")
	public ResponseEntity<?> getAllTransaction(){
		return ResponseEntity.ok(service.getAllTransactions());
	}
}
