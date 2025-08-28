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
@WebServlet("/delete")
public class DeleteUserServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id =Integer.parseInt(req.getParameter("id")) ;
		
		EmployeeDao dao=new EmployeeDao();
		 try {
			int delete=dao.delete(id);
			if(delete>0) {
				EmployeeEntity emp=new EmployeeEntity();
				List<EmployeeEntity> list=dao.printallemployee(emp);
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
