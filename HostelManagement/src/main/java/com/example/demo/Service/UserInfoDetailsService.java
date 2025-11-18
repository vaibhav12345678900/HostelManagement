package com.example.demo.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Admin;
import com.example.demo.Entity.MyUserInfo;
import com.example.demo.Repository.AdminRepo;
import com.example.demo.Repository.MyUserInfoRepo;

@Service
public class UserInfoDetailsService implements UserDetailsService{

	@Autowired
	MyUserInfoRepo repo;
	
	@Autowired
	AdminRepo adminRepo;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

	    // 1. Try normal users
	    Optional<MyUserInfo> userInfo = repo.findByEmail(email);
	    if (userInfo.isPresent()) {
	        MyUserInfo u = userInfo.get();
	        return User.builder()
	                .username(u.getEmail())
	                .password(u.getPassword())
	                .roles(u.getRoles().split(","))
	                .build();
	    }

	    // 2. Try admin table
	    Optional<Admin> admin = adminRepo.findByEmail(email);
	    if (admin.isPresent()) {
	        Admin a = admin.get();
	        return User.builder()
	                .username(a.getEmail())
	                .password(a.getPassword())
	                .roles(a.getRoles().split(",")) // SUPERADMIN, ADMIN
	                .build();
	    }

	    // 3. No one found
	    throw new UsernameNotFoundException("User not found with email: " + email);
	}


}
