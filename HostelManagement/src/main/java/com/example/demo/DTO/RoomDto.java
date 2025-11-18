package com.example.demo.DTO;

import java.util.List;

import com.example.demo.Entity.Room;

import lombok.Data;

@Data
public class RoomDto {

	private int floorId;
	private List<Room> room;
}
