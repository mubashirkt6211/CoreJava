package com;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/Loginpage")
public class LoginServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	resp.setContentType("text/html");
	PrintWriter writer = resp.getWriter();
	req.getRequestDispatcher("index.html");
	
	
	String username = req.getParameter("username");
	String password = req.getParameter("password");
	
	if(password.equals("admin123")) {
		writer.print("Welcome ,"+username);
		writer.print("<a href='LogoutServlet'></a>");
		HttpSession session = req.getSession();
		session.setAttribute("username", username);
	}else{  
        writer.print("Sorry, username or password error!");  
        req.getRequestDispatcher("link.html").include(req, resp);  
    }  
}
}
