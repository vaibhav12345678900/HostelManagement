package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.RoomDto;
import com.example.demo.Entity.Room;

public interface RoomService {

	void addRoom(RoomDto dto);
	Room getRoom(int id);
	List<Room> getAllRooms();
}
