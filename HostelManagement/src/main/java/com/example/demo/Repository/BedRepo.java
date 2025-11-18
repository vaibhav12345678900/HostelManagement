package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entity.Bed;

public interface BedRepo extends JpaRepository<Bed, Integer>{

	@Query(value = "Select b from Bed b where b.status =:status AND b.room.sharing =:sharing AND b.room.floor.building.hostel.id =:hostelId")
	List<Bed> getVacantBed(@Param("status") String status,@Param("sharing") int sharing,@Param("hostelId") int hostelId);
}
