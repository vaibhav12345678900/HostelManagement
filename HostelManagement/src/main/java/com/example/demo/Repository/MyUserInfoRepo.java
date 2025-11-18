package com.example.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.MyUserInfo;
import java.util.List;


public interface MyUserInfoRepo extends JpaRepository<MyUserInfo, Integer>{

	Optional<MyUserInfo> findByEmail(String email);
}
