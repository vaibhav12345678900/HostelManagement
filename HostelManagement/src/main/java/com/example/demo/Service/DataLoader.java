package com.example.demo.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.demo.Entity.Admin;
import com.example.demo.Repository.AdminRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class DataLoader implements CommandLineRunner {

	@Autowired
	AdminRepo repo;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Override
	public void run(String... args) throws Exception {
		
		if(!repo.existsByEmail("rambhusari5@gmail.com")) {
			Admin admin = new Admin();
			admin.setEmail("rambhusari5@gmail.com");
			admin.setName("Vaibhav Bhusari");
			admin.setPassword(encoder.encode("Vaibhav123"));
			admin.setRoles("SUPERADMIN");
			admin.setCreatedAt(LocalDateTime.now());
			repo.save(admin);
			log.info("Super admin created");
		}else {
			log.info("Super Admin already exists.");
		}
		
	}

}
