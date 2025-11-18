package com.example.demo.DTO;

import com.example.demo.Entity.Transaction;

import lombok.Data;

@Data
public class TransactionDto {

	private int bookingId;
	private Transaction transaction;
}
