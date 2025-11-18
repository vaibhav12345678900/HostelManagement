package com.example.demo.DTO;

import java.util.List;

import com.example.demo.Entity.Bed;

import lombok.Data;

@Data
public class BedDto {

	private int roomId;
	private List<Bed> bed;
	
	
}
