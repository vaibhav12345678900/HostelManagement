package com.example.demo.Entity;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Hostel_Bookings")
public class Booking {

	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private int bookingId;
	private String status;
	private LocalDate date;
	
	@OneToOne
	@JoinColumn(name = "userinfo_id")
	private MyUserInfo myUserInfo;
	
	@OneToOne
	@JoinColumn(name = "bed_id")
	private Bed bed;
	
	@OneToOne(mappedBy = "booking",cascade =  CascadeType.ALL)
	private Transaction transaction;
}
