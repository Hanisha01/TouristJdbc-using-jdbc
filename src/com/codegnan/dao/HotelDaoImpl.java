package com.codegnan.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.beans.Hotel;
import com.codegnan.connection.DBConnection;
import com.codegnan.exception.HotelNotFoundException;

public class HotelDaoImpl implements HotelDao {

	@Override
	public void save(Hotel hotel) {
		String sql = "INSERT INTO HOTEL(ID, NAME, LOCATION, RATING) VALUES (?,?,?,?)";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, hotel.getId());
			ps.setString(2, hotel.getName());
			ps.setString(3, hotel.getLocation());
			ps.setInt(4, hotel.getRating());
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected == 1) {
				System.out.println("Hotel saved: " + hotel);
			} else {
				System.out.println("Hotel record insertion failed");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Hotel> findAll() {
		List<Hotel> list = new ArrayList<>();
		String sql = "select * from hotel";
		try (Connection con = DBConnection.getConnection();
			 Statement st = con.createStatement();
			 ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new Hotel(rs.getInt("id"), rs.getString("name"), rs.getString("location"),
						rs.getInt("rating")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Hotel findByID(int id) throws HotelNotFoundException {
		String sql = "select * from hotel where id=?";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new Hotel(rs.getInt("id"), rs.getString("name"), rs.getString("location"),
						rs.getInt("rating"));
			} else {
				throw new HotelNotFoundException("Id Not found : " + id);
			}
		} catch (SQLException e) {
			throw new HotelNotFoundException("Database error: " + e.getMessage());
		}
	}

	@Override
	public void update(Hotel hotel) throws HotelNotFoundException {
		String sql = "Update Hotel set name=?,location=?,rating=? where id=?";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, hotel.getName());
			ps.setString(2, hotel.getLocation());
			ps.setInt(3, hotel.getRating());
			ps.setInt(4, hotel.getId());
			int rows = ps.executeUpdate();
			if (rows == 0) {
				throw new HotelNotFoundException("ID not Found for update : " + hotel.getId());
			} else {
				System.out.println("Hotel Updated succesfully " + hotel);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteByID(int id) throws HotelNotFoundException {
		String sql = "delete from hotel where id=?";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if (rows == 0) {
				throw new HotelNotFoundException("ID not Found for Delete : " + id);
			} else {
				System.out.println("Hotel deleted succesfully with id " + id);
			}
		} catch (SQLException e) {
			System.out.println("Delete failed: " + e.getMessage());
		}
	}
}
