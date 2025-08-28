package com.qis.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import com.qis.dao.LaptopDao;
import com.qis.entity.Laptop;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class Addservlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int lapno =Integer.parseInt(req.getParameter("no")) ;
		String lapname = req.getParameter("name");
		String lapmodel = req.getParameter("model");
		Laptop l=new Laptop(lapno, lapname, lapmodel);
		LaptopDao dao=new LaptopDao();
		try {
		int insert=dao.insert(l);
			if(insert>0) {
				resp.setContentType("text/html");
				PrintWriter writer=resp.getWriter();
				List<Laptop> alllaptop=dao.getalllaptop(l);
				writer.print("<table>"
						+ "<tr>"
						+ "<th>LaptopNo"
						+ "<th>LaptopName"
						+"<th>LaptopModel</th>"
						+"<th>actions</th>"
						+ "</tr>");
				for(Laptop i:alllaptop) {
					writer.print("<tr>");
					writer.print("<td>"+i.getLapno()+"</td>");
					writer.print("<td>"+i.getLapname()+"</td>");
					writer.print("<td>"+i.getLapmodel()+"</td>"
							+  "<td>"
							+ "<form action='DeleteLaptop' method='post' style='display:inline;'>"
							+ "<input type='hidden' name='laptopNo' value='" + i.getLapno() + "'/>"
							+ "<input type='submit' value='Delete'/>"
							+ "</form>"
							+"</td>"
							+  "<td>"
							+"<a href='update?lapno="+i.getLapno()+ "&lapname="+i.getLapname()+"&lapmodel="+i.getLapmodel()+"'>update</a>"
							+"</td>"
							+"</tr>");
				}
				writer.print("</table>");				
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(lapno+" "+lapname+" "+lapmodel);
		
	}
}