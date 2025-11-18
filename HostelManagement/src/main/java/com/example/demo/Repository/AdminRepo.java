package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.Entity.Admin;
import java.util.List;
import java.util.Optional;




public interface AdminRepo extends JpaRepository<Admin, Integer>{

	boolean existsByEmail(String email);
	
	Optional<Admin> findByEmail(String email);
}
