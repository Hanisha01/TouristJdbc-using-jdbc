package com.codegnan.service;
import java.util.List;
import com.codegnan.beans.Hotel;
import com.codegnan.dao.HotelDao;
import com.codegnan.dao.HotelDaoImpl;
import com.codegnan.exception.HotelNotFoundException;

public class HotelServiceImp implements HotelService {
	HotelDao hotelDao = new HotelDaoImpl();

	@Override
	public void addHotel(Hotel hotel) {
		hotelDao.save(hotel);
	}

	@Override
	public List<Hotel> getAll() {
		return hotelDao.findAll();
	}

	@Override
	public Hotel getHotelByID(int id) throws HotelNotFoundException {
		return hotelDao.findByID(id);
	}

	@Override
	public void updateHotel(Hotel hotel) throws HotelNotFoundException {
		hotelDao.update(hotel);
	}

	@Override
	public void deleteHotel(int id) throws HotelNotFoundException {
		hotelDao.deleteByID(id);
	}
}
