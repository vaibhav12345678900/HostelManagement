package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.Admin;

public interface RegisterAdmin {

	void registerAdmin(Admin admin);
	List<Admin> getAllAdmin();
}
