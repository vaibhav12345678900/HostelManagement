package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.RoomDto;
import com.example.demo.Entity.Floor;
import com.example.demo.Entity.Room;
import com.example.demo.Repository.FloorRepo;
import com.example.demo.Repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService{

	private RoomRepo roomRepo;
	private FloorRepo floorRepo;
	
	public RoomServiceImpl(RoomRepo roomRepo, FloorRepo floorRepo) {
		this.roomRepo = roomRepo;
		this.floorRepo = floorRepo;
	}

	@Override
	public void addRoom(RoomDto dto) {
		Floor floor = floorRepo.findById(dto.getFloorId()).get();
		
		dto.getRoom().forEach(room -> {
			room.setFloor(floor);
			floor.getRoom().add(room);
		});
		
		roomRepo.saveAll(dto.getRoom());
	}

	@Override
	public Room getRoom(int id) {
		// TODO Auto-generated method stub
		return roomRepo.findById(id).get();
	}

	@Override
	public List<Room> getAllRooms() {
		// TODO Auto-generated method stub
		return roomRepo.findAll();
	}

}
