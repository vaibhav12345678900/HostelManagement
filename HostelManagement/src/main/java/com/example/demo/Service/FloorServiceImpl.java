package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.FloorDto;
import com.example.demo.Entity.Building;
import com.example.demo.Entity.Floor;
import com.example.demo.Repository.BuildingRepo;
import com.example.demo.Repository.FloorRepo;

@Service
public class FloorServiceImpl implements FloorService{

	private BuildingRepo buildingRepo;
	private FloorRepo floorRepo;
	
	
	
	public FloorServiceImpl(BuildingRepo buildingRepo, FloorRepo floorRepo) {
		this.buildingRepo = buildingRepo;
		this.floorRepo = floorRepo;
	}

	@Override
	public void addFloor(FloorDto dto) {
		Building building = buildingRepo.findById(dto.getBuildingId()).get();
		
		building.getFloor().addAll(dto.getFloor());
		
		dto.getFloor().forEach(floor -> {floor.setBuilding(building);
						building.getFloor().add(floor);});
		
		floorRepo.saveAll(dto.getFloor());
		
	}

	@Override
	public Floor getFloor(int id) {
		// TODO Auto-generated method stub
		return floorRepo.findById(id).get();
	}

}
