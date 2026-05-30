package com.codegnan.service;
import java.util.List;
import com.codegnan.beans.Hotel;
import com.codegnan.exception.HotelNotFoundException;

public interface HotelService {
	void addHotel(Hotel hotel);
	List<Hotel> getAll();
	Hotel getHotelByID(int id) throws HotelNotFoundException;
	void updateHotel(Hotel hotel) throws HotelNotFoundException;
	void deleteHotel(int id) throws HotelNotFoundException;
}
