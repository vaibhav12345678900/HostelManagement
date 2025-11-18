package com.example.demo.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.MyUserInfo;
import com.example.demo.Repository.MyUserInfoRepo;

@Service
public class RegisterUserServiceImpl implements RegisterUserService{

	@Autowired
	MyUserInfoRepo repo;
	
	@Autowired
	PasswordEncoder encoder;
	
	@Override
	public void registerNormalUsers(MyUserInfo info) {
		info.setPassword(encoder.encode(info.getPassword()));
		info.setRoles("USER");
		info.setCreatedAt(LocalDateTime.now());
		repo.save(info);
	}

	@Override
	public List<MyUserInfo> getAllRegisteredUsers() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
