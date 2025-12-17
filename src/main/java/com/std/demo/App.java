package com.std.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.std.demo.db.DBConnection;

public class App 
{
    public static void main( String[] args )
    {
    	Connection con = DBConnection.dbConnection();
    	Scanner sc = new Scanner(System.in);
    	int choice = 0;
    	
    	do {
    		System.out.println("1. Add Student");
    		System.out.println("2. Display All Students");
    		System.out.println("3. Search Student by Id");
    		System.out.println("4. Update Student");
    		System.out.println("5. Delete Student");
    		System.out.println("6. Exit");
    		
    		System.out.println("Enter your choice");
    		choice =sc.nextInt();
    		
    		switch(choice) {
    		case 1 : addStudent(con,sc);
    		break;
    		case 2 : displayStudent(con);
    		break;
    		case 3 : searchStudent(con,sc);
    		break;
    		case 4 : updateStudent(con,sc);
    		break;
    		case 5 : deleteStudent(con,sc);
    		break;
    		case 6 :
    			System.out.println("Exiting..........");
    		break;
    		default :
    			System.out.println("Invalide choice");
    		}
    	}
    	while(choice!=6);
    		
    	}
    
    public static void addStudent(Connection con,Scanner sc) {
    	
    	System.out.println("Enter Name :");
    	String name = sc.next();
    	
    	System.out.println("Enter Phone Number :");
    	String phone = sc.next();
    	
    	System.out.println("Enter City :");
    	String city = sc.next();
    	
    	String query = "insert into Student(std_name,std_phone,std_city) value(?,?,?)";
    	
    	PreparedStatement pr;
		try {
			pr = con.prepareStatement(query);
		   	pr.setString(1, name);
		   	pr.setString(2, phone);
		   	pr.setString(3, city);
		   	
		   	int rows = pr.executeUpdate();
		   	if(rows>0) {
		   		System.out.println("Student Inserted......");
		   	}
		} catch (SQLException e) {
			e.printStackTrace();
		}
 
    	
    }
    public static void  displayStudent(Connection con) {
    	
    	String query = "select * from Student";
    	try {
			Statement st = con.createStatement();
			ResultSet result = st.executeQuery(query);
			System.out.println("All Student info...");
			while(result.next()) {
				System.out.println("Student Id :"+result.getInt(1));
				System.out.println("Student Name :"+result.getString(2));
				System.out.println("Student Name :"+result.getString(3));
				System.out.println("Student Name :"+result.getString(4));
			}
		}
    	catch (SQLException e) 
    	{
			e.printStackTrace();
		}
    	
    }
    public static void searchStudent(Connection con,Scanner sc) {
    	System.out.println("Enter Student ID :");
    	int id = sc.nextInt();
    	
    	String query = "select * from student where std_id=?";
    	
    	PreparedStatement pr;
    	try {
			 pr = con.prepareStatement(query);
			 pr.setInt(1, id);
			 
			 ResultSet result = pr.executeQuery();
			 
			 if(result.next()) {
				 System.out.println("...........Student Info By ID .........");
				 System.out.println("Student Id :"+result.getInt(1));
				 System.out.println("Student Name :"+result.getString(2));
				 System.out.println("Student Name :"+result.getString(3));
				 System.out.println("Student Name :"+result.getString(4));
			 }
		}
    	catch (SQLException e) 
    	{
			e.printStackTrace();
		}
    	
    }
    public static void updateStudent(Connection con,Scanner sc) {
    	
    	System.out.println("Enter Student Id :");
    	int id = sc.nextInt();
    	
    	System.out.println("Enter Student Name :");
    	String name = sc.next();
    	
    	System.out.println("Enter Student Phone Number :");
    	int phone = sc.nextInt();
    	
    	System.out.println("Enter Student City :");
    	String city = sc.next();
    	
    	String query = "update student set std_name =?,std_phone =?,std_city =? where std_id =?";
    	
		try {
			PreparedStatement pr = con.prepareStatement(query);
			pr.setString(1, name);
			pr.setInt(2, phone);
	    	pr.setString(3, city);
	    	pr.setInt(4, id);
	    	
	    	int rows = pr.executeUpdate();
	    	
	    	if(rows>0) {
	    		System.out.println("..........Student Updated......");
	    	}
	    	else
	    	{
	    		System.out.println(".....Student Id Is Not Found....");
	    	}
		} 
		catch (SQLException e)
		{
			e.printStackTrace();
		}
    	
}
    public static void deleteStudent(Connection con,Scanner sc) {
    	
    	 System.out.println("Enter Id :");
    	 int id = sc.nextInt();
    	 
    	 String query = "delete from student where std_id =?";
    	 
    	 PreparedStatement pr;
    	 try {
			 pr = con.prepareStatement(query);
			 pr.setInt(1, id);
			 
			 int rows = pr.executeUpdate();
			 
			 if(rows == 1) {
				 System.out.println("....Student Deleted......");
			 }
			 else
			 {
				 System.out.println(".....Student Id is Not Found...");
			 }
		} 
    	 catch (SQLException e)
    	 {
			e.printStackTrace();
		}
    }
}
    