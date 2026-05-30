package com.codegnan.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String jdbc_url = "jdbc:mysql://localhost:3306/jdbcproject";
	private static final String username = "root";
	private static final String password = "root";

	public static Connection getConnection() {
		Connection con = null;
		try {
			con = DriverManager.getConnection(jdbc_url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
}
