package com.example.demo.Service;

import com.example.demo.DTO.BookingDto;
import com.example.demo.Entity.Booking;

public interface BookingService {

	void addBooking(BookingDto dto);
	Booking getBooking(int id);
}
