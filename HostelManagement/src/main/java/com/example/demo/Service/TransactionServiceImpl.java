package com.example.demo.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.TransactionDto;
import com.example.demo.Entity.Bed;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.Transaction;
import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.BookingRepo;
import com.example.demo.Repository.TransactionRepo;

@Service
public class TransactionServiceImpl implements TransactionService{

	private BookingRepo bookingRepo;
	
	private TransactionRepo transactionRepo;
	
	private BedRepo bedRepo;
	
	public TransactionServiceImpl(BookingRepo bookingRepo, TransactionRepo transactionRepo, BedRepo bedRepo) {
		this.bookingRepo = bookingRepo;
		this.transactionRepo = transactionRepo;
		this.bedRepo = bedRepo;
	}

	@Override
	public void initiateTransaction(TransactionDto dto) {
		Booking booking = bookingRepo.findById(dto.getBookingId()).get();
		Transaction transaction = dto.getTransaction();
		
		transaction.setTxnTime(LocalDateTime.now());
		transaction.setBooking(booking);
		booking.setTransaction(transaction);
		booking.setStatus("Completed");
		booking.getBed().setStatus("Occupied");
		
		bedRepo.save(booking.getBed());
		transactionRepo.save(transaction);
		bookingRepo.save(booking);
		
	}

	

	@Override
	public List<Transaction> getAllTransactions() {
		// TODO Auto-generated method stub
		return transactionRepo.findAll();
	}



	@Override
	public Transaction getTransaction(int id) {
		// TODO Auto-generated method stub
		return transactionRepo.findById(id).get();
	}





	
	
}
