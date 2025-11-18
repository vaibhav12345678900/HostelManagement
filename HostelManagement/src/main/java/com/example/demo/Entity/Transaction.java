package com.example.demo.Entity;

import java.time.LocalDateTime;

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
@Table(name = "Hostel_Transaction")
public class Transaction {

	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private int transactionId;
	private double amount;
	private String status;
	private String paymentMethod;
	private LocalDateTime txnTime;
	
	@OneToOne
	@JoinColumn(name = "booking_id")
	private Booking booking;
	
	
}
