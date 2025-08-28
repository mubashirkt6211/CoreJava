package pack;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;
@WebServlet("/SecondServlet")
public class SecondServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	Cookie[] cookies = req.getCookies();
//	String name = cookies[0].getValue();
	
//	String name = req.getParameter("name");
	HttpSession session = req.getSession();
//	Object attribute = session.getAttribute("name");
	String name = (String)session.getAttribute("name");
	
	resp.setContentType(name);
	PrintWriter Writer = resp.getWriter();
	Writer.print("<h1>Welcome "+" "+name+"</h1>");
	
}
}
