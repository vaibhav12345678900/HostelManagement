package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.Hostel;

public interface HostelService {

	void addHostel(Hostel hostel);
	Hostel getHostel(int id);
	List<Hostel> getAllHostels();
}
