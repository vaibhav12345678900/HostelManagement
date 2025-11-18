package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Building;

public interface BuildingRepo extends JpaRepository<Building, Integer>{

}
