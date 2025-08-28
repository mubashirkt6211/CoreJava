package com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/save")
public class Coonection extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int orderid =Integer.parseInt( req.getParameter("orderId"));
	int deliid =Integer.parseInt( req.getParameter("deliveryBoyId"));
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/telious","root","root");
		PreparedStatement stmt=conn.prepareStatement("insert into connection (order_id,deli_id) values (?,?)");
		stmt.setInt(1, orderid);
		stmt.setInt(2, deliid);
		stmt.executeUpdate();
		conn.close();
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
