package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.BedDto;
import com.example.demo.DTO.BedResponseDto;
import com.example.demo.Entity.Bed;
import com.example.demo.Entity.Building;
import com.example.demo.Entity.Floor;
import com.example.demo.Entity.Room;
import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.RoomRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BedServiceImpl implements BedService{

	private RoomRepo repo;
	private BedRepo bedRepo;
	
	
	public BedServiceImpl(RoomRepo repo, BedRepo bedRepo) {
		this.repo = repo;
		this.bedRepo = bedRepo;
	}

	@Override
	public void addBed(BedDto dto) {
		Room room = repo.findById(dto.getRoomId()).get();
		
		dto.getBed().forEach(bed -> {
			bed.setRoom(room);
			room.getBed().add(bed);
		});
		
		bedRepo.saveAll(dto.getBed());
	}

	@Override
	public Bed getBed(int bed) {
		// TODO Auto-generated method stub
		return bedRepo.findById(bed).get();
	}

	@Override
	public List<Bed> getAllBeds() {
		// TODO Auto-generated method stub
		return bedRepo.findAll();
	}

	@Override
	public List<BedResponseDto> getVacantBed(String status, int sharing, int hostelId) {
		//list of available beds
		List<Bed> listBed = bedRepo.getVacantBed(status, sharing, hostelId);
		//list of vacant beds for response
		List<BedResponseDto> vacantBed = new ArrayList<>();
		
		BedResponseDto dto = new BedResponseDto();
		
		listBed.forEach(bed -> {
			Room room = bed.getRoom();
			Floor floor = room.getFloor();
			Building building = floor.getBuilding();
			
			dto.setRoomNo(room.getRoomNo());
			dto.setFloorNo(floor.getFloorNo());
			dto.setPrice(bed.getPrice());
			dto.setBuildingName(building.getName());
			dto.setHostelName(building.getHostel().getName());
			
			vacantBed.add(dto);
		});
		
		log.info("{} "+vacantBed);
		return vacantBed;
		
	}

	
}
