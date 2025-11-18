package com.example.demo.Service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.example.demo.DTO.BookingDto;
import com.example.demo.Entity.Bed;
import com.example.demo.Entity.Booking;
import com.example.demo.Entity.MyUserInfo;
import com.example.demo.Entity.Transaction;
import com.example.demo.Repository.BedRepo;
import com.example.demo.Repository.BookingRepo;
import com.example.demo.Repository.MyUserInfoRepo;
import com.example.demo.Repository.TransactionRepo;

@Service
public class BookingServiceImpl implements BookingService{

	
	private BookingRepo bookingRepo;
	
	private MyUserInfoRepo userInfoRepo;
	
	private BedRepo bedRepo;
	
	private TransactionRepo transactionRepo;
	
	public BookingServiceImpl(BookingRepo bookingRepo, MyUserInfoRepo userInfoRepo, BedRepo bedRepo,
			TransactionRepo transactionRepo) {
		this.bookingRepo = bookingRepo;
		this.userInfoRepo = userInfoRepo;
		this.bedRepo = bedRepo;
		this.transactionRepo = transactionRepo;
	}

	@Override
	public void addBooking(BookingDto dto) {
		MyUserInfo userInfo = userInfoRepo.findById(dto.getUserId()).get();
		Bed bed = bedRepo.findById(dto.getBedId()).get();
		
		Booking booking = new Booking();
		booking.setDate(LocalDate.now());
		booking.setStatus("In-Progress");
		
		booking.setMyUserInfo(userInfo);
		booking.setBed(bed);
		
		
		userInfo.setBooking(booking);
		bed.setBooking(booking);
		
		
		bookingRepo.save(booking);
		
	}

	@Override
	public Booking getBooking(int id) {
		return bookingRepo.findById(id).get();
	}

}
