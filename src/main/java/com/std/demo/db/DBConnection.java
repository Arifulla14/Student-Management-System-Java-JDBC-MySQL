package com.std.demo.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	public static  Connection dbConnection() {
		Connection con = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");	
			String url = "jdbc:mysql://localhost:3306/Student_Management";
			String un = "root";
			String pw = "Dhoni@07";
			 con = DriverManager.getConnection(url, un, pw);		
		}
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return con;
	}

}
