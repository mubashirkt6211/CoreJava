package com.mgm.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import com.mgm.dao.booksdao;
import com.mgm.entity.Books;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/updatebooks")
public class UpdateSuccess extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int  bookno =Integer.parseInt(req.getParameter("bookno"));
		String title = req.getParameter("title");
		String author = req.getParameter("author");
		int price = Integer.parseInt(req.getParameter("price")) ;
		int stock =Integer.parseInt( req.getParameter("stock"));
		Books bk=new Books(bookno, title, author, price, stock);
//		System.out.println(bk);
		booksdao dao=new booksdao();
		  try {
			int update=dao.update(bk);
			if(update>0) {
//				System.out.println("inserted Success");
				
				
				resp.setContentType("text/html");
				PrintWriter writer=resp.getWriter();
				List<Books> allbooks=dao.printallbooks(bk);
				writer.print("<table style='border-collapse: collapse; width: 90%; margin: 20px auto; font-family: Arial, sans-serif;'>"
					    + "<tr style='background-color: #4CAF50; color: white;'>"
					    + "<th style='padding: 10px; border: 1px solid #ddd;'>Book No</th>"
					    + "<th style='padding: 10px; border: 1px solid #ddd;'>Title</th>"
					    + "<th style='padding: 10px; border: 1px solid #ddd;'>Author</th>"
					    + "<th style='padding: 10px; border: 1px solid #ddd;'>Price</th>"
					    + "<th style='padding: 10px; border: 1px solid #ddd;'>Stock</th>"
					    + "<th style='padding: 10px; border: 1px solid #ddd;'>Actions</th>"
					    + "</tr>");

					for (Books i : allbooks) {
					    writer.print("<tr style='background-color: #f9f9f9;'>");
					    writer.print("<td style='padding: 8px; border: 1px solid #ddd; text-align: center;'>" + i.getBookno() + "</td>");
					    writer.print("<td style='padding: 8px; border: 1px solid #ddd;'>" + i.getTitle() + "</td>");
					    writer.print("<td style='padding: 8px; border: 1px solid #ddd;'>" + i.getAuthor() + "</td>");
					    writer.print("<td style='padding: 8px; border: 1px solid #ddd; text-align: right;'>₹" + i.getPrice() + "</td>");
					    writer.print("<td style='padding: 8px; border: 1px solid #ddd; text-align: center;'>" + i.getStock() + "</td>");

					    writer.print("<td style='padding: 8px; border: 1px solid #ddd; text-align: center;'>"
					        + "<form action='Delete' method='post' style='display:inline;'>"
					        + "<input type='hidden' name='bookno' value='" + i.getBookno() + "'/>"
					        + "<input type='submit' value='Delete' style='padding:5px 10px; background-color:#f44336; color:white; border:none; cursor:pointer;'/>"
					        + "</form> "
					        + "<a href='update?no=" + i.getBookno() + 
					        "&title=" + i.getTitle() + 
					        "&author=" +i.getAuthor() + 
					        "&price=" + i.getPrice() + 
					        "&stock=" + i.getStock() + "'+\"style='margin-left: 10px; padding:5px 10px; background-color:#2196F3; color:white; text-decoration:none; border-radius:3px;'>update</a>"

//					        + "style='margin-left: 10px; padding:5px 10px; background-color:#2196F3; color:white; text-decoration:none; border-radius:3px;'>Update</a>"
					        + "</td>");

					    writer.print("</tr>");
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
