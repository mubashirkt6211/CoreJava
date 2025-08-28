package com;

import java.io.IOException;
import java.io.PrintWriter;

import entity.EmployeeEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/update")
public class EmplyeeUpdateServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id =Integer.parseInt(req.getParameter("id")) ;
	String name = req.getParameter("name");
	String role =req.getParameter("role") ;
	int age =Integer.parseInt(req.getParameter("age")) ;
	EmployeeEntity emp=new EmployeeEntity(id, name, role, age);
	
	resp.setContentType("text/html");
	PrintWriter writer = resp.getWriter();
	writer.print( "<form action='updateemployee' method='post' style='max-width: 400px; margin: auto; padding: 20px; border: 1px solid #ccc; border-radius: 10px; font-family: Arial, sans-serif; background-color: #f9f9f9;'>"
		    + "<input type='hidden' name='bookno' value='" + emp.getEmp_id() + "'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Title:</label>"
		    + "<input type='text' name='title' value='" + emp.getEmp_name()+ "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Author:</label>"
		    + "<input type='text' name='author' value='" + emp.getEmp_role() + "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Price:</label>"
		    + "<input type='text' name='price' value='" +emp.getEmp_age() + "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"


		    + "<input type='submit' value='Update' style='margin-top: 20px; padding: 10px 20px; background-color: #4CAF50; color: white; border: none; border-radius: 5px; cursor: pointer;'/>"
		    + "</form>");
}
}
