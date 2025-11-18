package com.example.demo.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Building {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private int floors;
	private String name;
	private String warden;
	
	
	@ManyToOne
	@JoinColumn(name = "hostel_id")
	private Hostel hostel;
	
	@JsonBackReference
	@OneToMany(mappedBy = "building")
	private List<Floor> floor;
}
