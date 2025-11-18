package com.example.demo.Service;

import com.example.demo.DTO.FloorDto;
import com.example.demo.Entity.Floor;

public interface FloorService {
	
	void addFloor(FloorDto dto);
	Floor getFloor(int id);
}
