package com.example.demo.DTO;

import lombok.Data;

@Data
public class BedResponseDto {

	private int roomNo;
	private int floorNo;
	private String buildingName;
	private String hostelName;
	private double price;
}
