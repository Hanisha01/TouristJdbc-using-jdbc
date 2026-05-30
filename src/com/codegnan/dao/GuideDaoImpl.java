package com.codegnan.dao;
import com.codegnan.connection.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.codegnan.beans.Guide;
import com.codegnan.exception.GuideNotFoundException;

public class GuideDaoImpl implements GuideDao {

	@Override
	public void save(Guide guide) {
		String sql = "INSERT INTO GUIDE(ID, NAME, LANGUAGE, EXPERIENCE) VALUES (?,?,?,?)";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, guide.getId());
			ps.setString(2, guide.getName());
			ps.setString(3, guide.getLanguage());
			ps.setInt(4, guide.getExperience());
			int rowsAffected = ps.executeUpdate();
			if (rowsAffected == 1) {
				System.out.println("Guide saved: " + guide);
			} else {
				System.out.println("Guide record insertion failed");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Guide> findAll() {
		List<Guide> list = new ArrayList<>();
		String sql = "select*from guide";
		try (Connection con = DBConnection.getConnection();
			 Statement st = con.createStatement();
			 ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(new Guide(rs.getInt("id"), rs.getString("name"), rs.getString("language"),
						rs.getInt("experience")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Guide findByID(int id) throws GuideNotFoundException {
		String sql = "select*from guide where id=?";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new Guide(rs.getInt("id"), rs.getString("name"), rs.getString("language"),
						rs.getInt("experience"));
			} else {
				throw new GuideNotFoundException("Id Not found : " + id);
			}
		} catch (SQLException e) {
			throw new GuideNotFoundException("Database error: " + e.getMessage());
		}
	}

	@Override
	public void update(Guide guide) throws GuideNotFoundException {
		String sql = "Update Guide set name=?,language=?,experience=? where id=?";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, guide.getName());
			ps.setString(2, guide.getLanguage());
			ps.setInt(3, guide.getExperience());
			ps.setInt(4, guide.getId());
			int rows = ps.executeUpdate();
			if (rows == 0) {
				throw new GuideNotFoundException("ID not Found for updatee : " + guide.getId());
			} else {
				System.out.println("Guide Updated succesfully " + guide);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteByID(int id) throws GuideNotFoundException {
		String sql = "delete from guide where id=?";
		try (Connection con = DBConnection.getConnection();
			 PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if (rows == 0) {
				throw new GuideNotFoundException("ID not Found for Delete : " + id);
			} else {
				System.out.println("Guide deleted  succesfully with id " + id);
			}
		} catch (SQLException e) {
			System.out.println("Delete failed: " + e.getMessage());
		}
	}
}