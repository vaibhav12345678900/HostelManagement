package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Hostel;

public interface HostelRepo extends JpaRepository<Hostel, Integer>{

}
