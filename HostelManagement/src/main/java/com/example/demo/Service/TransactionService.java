package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.TransactionDto;
import com.example.demo.Entity.Transaction;

public interface TransactionService {

	void initiateTransaction(TransactionDto dto);
	Transaction getTransaction(int id);
	List<Transaction> getAllTransactions();
}
