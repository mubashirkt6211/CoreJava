package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import Dao.EmployeeDao;
import entity.EmployeeEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class Servlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id =Integer.parseInt(req.getParameter("id")) ;
	String name = req.getParameter("name");
	String role =(req.getParameter("role")) ;
	int age =Integer.parseInt(req.getParameter("age")) ;
	
//	System.out.println(name+" "+age+" "+place+" "+salary);
	EmployeeEntity emp=new EmployeeEntity(id, name, role, age);
	
	
	EmployeeDao dao=new EmployeeDao();
	try {
		int insert= dao.insert(emp);
		if(insert>0) {
			System.out.println("Success");
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

	
	try {
		List<EmployeeEntity> list=dao.printallemployee(emp);
		req.setAttribute("emplist", list);
//		req.setAttribute("name", name);
//		req.setAttribute("age", age);
//		req.setAttribute("place", place);
//		req.setAttribute("salary", salary);
		
		req.getRequestDispatcher("display.jsp").forward(req, resp);
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
}
}
