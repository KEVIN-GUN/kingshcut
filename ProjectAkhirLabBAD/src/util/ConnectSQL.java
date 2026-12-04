package util;

import java.sql.*;

public class ConnectSQL {
	
	private static ConnectSQL Instance;
	
	private final String USERNAME = "root";
	private final String PASSWORD = "";
	private final String HOST = "localhost:3306";
	private final String DATABASE = "kingshcut";
	private final String CONNECTION = String.format("jdbc:mysql://%s/%s", HOST, DATABASE);
	
	private Connection conn;

	private ConnectSQL() {
		// Membuat connectionnya
		try {
			conn = DriverManager.getConnection(CONNECTION, USERNAME, PASSWORD);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static ConnectSQL getInstance() {
		if (Instance == null) {
			Instance = new ConnectSQL();
		}
		return Instance;
	}
	
	public Connection getConnection() {
		return conn;
	}

}
