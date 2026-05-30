package com.codegnan.dao;

import java.util.List;
import com.codegnan.beans.Hotel;
import com.codegnan.exception.HotelNotFoundException;

public interface HotelDao {
	void save(Hotel hotel);
	List<Hotel> findAll();
	Hotel findByID(int id) throws HotelNotFoundException;
	void update(Hotel hotel) throws HotelNotFoundException;
	void deleteByID(int id) throws HotelNotFoundException;
}
