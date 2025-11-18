package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.BedDto;
import com.example.demo.DTO.BedResponseDto;
import com.example.demo.Entity.Bed;

public interface BedService {

	void addBed(BedDto dto);
	Bed getBed(int bed);
	List<Bed> getAllBeds();
	List<BedResponseDto> getVacantBed(String status,int sharing,int hostelId);
}
