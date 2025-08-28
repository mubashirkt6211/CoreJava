package com.qis.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import com.qis.dao.LaptopDao;
import com.qis.entity.Laptop;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class update extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		int lapno =Integer.parseInt(req.getParameter("lapno")) ;
		String name = req.getParameter("lapname");
		String model = req.getParameter("lapmodel");
		Laptop l=new Laptop(lapno, name, model);
//		System.out.println(l);
		
		resp.setContentType("text/html");
		PrintWriter writer=resp.getWriter();
		writer.print("<form action='UpdateLaptop' method='post'>"
        + "<input type='hidden' name='lapno'  value='" + l.getLapno()   + "'/><br/>" +"<br>"+"<br>"
        + "<label>New Name :</label>"
        + "<input type='text'   name='lapname'  value='" + l.getLapname() + "'/><br/>" +"<br>"+"<br>"
        + "<label>New Model :</label>"
        + "<input type='text'   name='lapmodel' value='" + l.getLapmodel()+ "'/><br/>" +"<br>"+"<br>"
        + "<input type='submit' value='Update' />"
        +"</form>");	
	}

}
