package com;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import Dao.EmployeeDao;
import entity.EmployeeEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/updateemployee")
public class UpdateSuccessServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id =Integer.parseInt(req.getParameter("id")) ;
		String name = req.getParameter("name");
		String role =req.getParameter("role") ;
		int age =Integer.parseInt(req.getParameter("age")) ;
		EmployeeEntity em=new EmployeeEntity(id, name, role, age);
		EmployeeDao dao=new EmployeeDao();
		 try {
			int update=dao.update(em);
			if(update>0) {
				List<EmployeeEntity> list=dao.printallemployee(em);
				req.setAttribute("emplist", list);
				req.getRequestDispatcher("display.jsp").forward(req, resp);
				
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
