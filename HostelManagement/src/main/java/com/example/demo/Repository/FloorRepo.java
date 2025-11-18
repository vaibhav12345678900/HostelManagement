package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Floor;

public interface FloorRepo extends JpaRepository<Floor, Integer>{

}
