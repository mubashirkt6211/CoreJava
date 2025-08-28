package pac;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	resp.setContentType("text/html");
	PrintWriter writer = resp.getWriter();
	
	req.getRequestDispatcher("link.html").include(req, resp);
	
	Cookie ck=new Cookie("name", " ");
	ck.setMaxAge(0);
	resp.addCookie(ck);
	 
	writer.print("<h1>Logout Success</h1>");
	
	
	
}
}
