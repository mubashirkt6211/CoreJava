package pack;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/save")
public class MyServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name = req.getParameter("name");
	
	//using cookies
//	Cookie ck=new Cookie("name", name);
//	resp.addCookie(ck);
	
	
	//Using httpSession
	HttpSession session = req.getSession();
	session.setAttribute("name",name);
	
	resp.setContentType(name);
	PrintWriter Writer = resp.getWriter();
	Writer.print("<h1>Welcome "+" "+name+"</h1>");
	Writer.print("<a href='SecondServlet'>click</a>");
	
	//using HiddenFormFilling
//	Writer.print("<form action='SecondServlet' method='get'>");
//	Writer.print("<input type='hidden' name=name value='"+name+"'>");
//	Writer.print("<input type='submit'>");
	
	
	//using URL rewriting
//	Writer.print("<a href='SecondServlet?name="+name+"'>click</a>");
}
}
