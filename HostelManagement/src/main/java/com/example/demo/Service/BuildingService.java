package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.BuildingDto;
import com.example.demo.Entity.Building;

public interface BuildingService {

	void addBuilding(BuildingDto dto);
	Building getBuilding(int id);
	List<Building> getAllBuildings();
}
