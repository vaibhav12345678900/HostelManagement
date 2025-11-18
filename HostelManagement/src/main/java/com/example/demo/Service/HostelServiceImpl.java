package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Hostel;
import com.example.demo.Repository.HostelRepo;

import jakarta.websocket.server.ServerEndpoint;

@Service
public class HostelServiceImpl implements HostelService{

	@Autowired
	HostelRepo hostelRepo;
	
	@Override
	public void addHostel(Hostel hostel) {
		hostelRepo.save(hostel);
	}

	@Override
	public Hostel getHostel(int id) {
		
		return hostelRepo.findById(id).get();
	}

	@Override
	public List<Hostel> getAllHostels() {
		return hostelRepo.findAll();
	}

	
}
