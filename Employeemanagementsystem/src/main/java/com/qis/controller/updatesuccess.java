package com.qis.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import com.qis.dao.LaptopDao;
import com.qis.entity.Laptop;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/UpdateLaptop")
public class updatesuccess extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int lapno =Integer.parseInt(req.getParameter("lapno")) ;
		String name = req.getParameter("lapname");
		String model = req.getParameter("lapmodel");
		Laptop l=new Laptop(lapno, name, model);
//		System.out.println(l);
		
		
		LaptopDao dao=new LaptopDao();
		try {
			int update = dao.update(l);
//			System.out.println(l);
			if(update>0) {
				resp.setContentType("text/html");
				PrintWriter writer=resp.getWriter();
				List<Laptop> printalllaptop=dao.getalllaptop(l);
				writer.print("<table>"
						+ "<tr>"
						+ "<th>LaptopNo"
						+ "<th>LaptopName"
						+"<th>LaptopModel</th>"
						+"<th>actions</th>"
						+ "</tr>");
				for(Laptop i:printalllaptop) {
					writer.print("<tr>");
					writer.print("<td>"+i.getLapno()+"</td>");
					writer.print("<td>"+i.getLapname()+"</td>");
					writer.print("<td>"+i.getLapmodel()+"</td>");
			}
			}		
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	}

	
