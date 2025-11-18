package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.BuildingDto;
import com.example.demo.Entity.Building;
import com.example.demo.Entity.Hostel;
import com.example.demo.Repository.BuildingRepo;
import com.example.demo.Repository.HostelRepo;

@Service
public class BuildingServiceImpl implements BuildingService{

	private HostelRepo hostelRepo;
	
	private BuildingRepo buildingRepo;
	
	
	public BuildingServiceImpl(HostelRepo hostelRepo, BuildingRepo buildingRepo) {
		this.hostelRepo = hostelRepo;
		this.buildingRepo = buildingRepo;
	}

	@Override
	public void addBuilding(BuildingDto dto) {
		Hostel hostel = hostelRepo.findById(dto.getHostelId()).get();
		Building building = dto.getBuilding();
		
		hostel.getBuilding().add(building);
		building.setHostel(hostel);
		
		buildingRepo.save(building);
		
	}

	@Override
	public Building getBuilding(int id) {
		
		return buildingRepo.findById(id).get();
	}

	@Override
	public List<Building> getAllBuildings() {
		// TODO Auto-generated method stub
		return buildingRepo.findAll();
	}

}
