package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.security.Provider.Service;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/submit")
public class Employee extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String id1 = req.getParameter("id");
		int id = Integer.parseInt(id1);
		
		String name = req.getParameter("name");
		
		String age1 = req.getParameter("age");
		int age = Integer.parseInt(age1);
		
		String city = req.getParameter("city");
		
		String department = req.getParameter("department");
		
		String salary1 = req.getParameter("salary");
		int salary = Integer.parseInt(salary1);
		
		String experience = req.getParameter("experience");
		int exp = Integer.parseInt(experience);
		
		String gender = req.getParameter("gender");
		
		String address = req.getParameter("address");
		
		String email = req.getParameter("email");
		
		String country = req.getParameter("country");
		
		String state = req.getParameter("state");
		
		PrintWriter out = resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee","root", "2807");
			PreparedStatement ps = c.prepareStatement("insert into employee(id,name,age,city,department,salary,experience,gender,address,email,country,state)" + "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)");
				
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, age);
			ps.setString(4, city);
			ps.setString(5, department);
			ps.setInt(6, salary);
			ps.setInt(7, exp);
			ps.setString(8, gender);
			ps.setString(9, address);
			ps.setString(10, email);
			ps.setString(11, country);
			ps.setString(12, state);
			
			int check = ps.executeUpdate();
			
			if(check > 0) {
				out.println("Data is Inserted...");
			}
			else {
				out.println("Data is Not Inserted");
			
				c.close();			
				}
			
		}
		catch(Exception e) {
			out.println("Error: " + e.getMessage());
		}
		
	}
	
}


