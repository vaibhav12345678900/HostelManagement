package com.example.demo.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Admin;
import com.example.demo.Repository.AdminRepo;

@Service
public class RegisterAdminImpl implements RegisterAdmin{

	@Autowired
	AdminRepo repo;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Override
	public void registerAdmin(Admin admin) {
		// TODO Auto-generated method stub
		admin.setRoles("ADMIN");
		admin.setPassword(encoder.encode(admin.getPassword()));
		admin.setCreatedAt(LocalDateTime.now());
		repo.save(admin);
	}

	@Override
	public List<Admin> getAllAdmin() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
