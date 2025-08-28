package com.mgm.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.mgm.dao.booksdao;
import com.mgm.entity.Books;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/update")
public class Update extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int  bookno =Integer.parseInt(req.getParameter("no"));
	String title = req.getParameter("title");
	String author = req.getParameter("author");
	int price = Integer.parseInt(req.getParameter("price")) ;
	int stock =Integer.parseInt( req.getParameter("stock"));
	Books b=new Books(bookno, title, author, price, stock);
//	System.out.println(b);
	resp.setContentType("text/html");
	PrintWriter writer=resp.getWriter();
	writer.print(
		    "<form action='updatebooks' method='post' style='max-width: 400px; margin: auto; padding: 20px; border: 1px solid #ccc; border-radius: 10px; font-family: Arial, sans-serif; background-color: #f9f9f9;'>"
		    + "<input type='hidden' name='bookno' value='" + b.getBookno() + "'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Title:</label>"
		    + "<input type='text' name='title' value='" + b.getTitle() + "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Author:</label>"
		    + "<input type='text' name='author' value='" + b.getAuthor() + "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Price:</label>"
		    + "<input type='text' name='price' value='" + b.getPrice() + "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"

		    + "<label style='display: block; margin-top: 15px;'>New Stock:</label>"
		    + "<input type='text' name='stock' value='" + b.getStock() + "' style='width: 100%; padding: 8px; margin-top: 5px;'/>"

		    + "<input type='submit' value='Update' style='margin-top: 20px; padding: 10px 20px; background-color: #4CAF50; color: white; border: none; border-radius: 5px; cursor: pointer;'/>"
		    + "</form>"
		);

}
}
