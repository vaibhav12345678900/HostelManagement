package com.example.demo.DTO;

import java.util.List;

import com.example.demo.Entity.Floor;

import lombok.Data;

@Data
public class FloorDto {

	private int buildingId;
	private List<Floor> floor;
}
