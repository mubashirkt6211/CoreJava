package pac;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	resp.setContentType("text/html");
	PrintWriter writer = resp.getWriter();
	
	String username = req.getParameter("username");
	String password = req.getParameter("password");
	if(password.equals("admin123")) {
		
		writer.print("<h1>Login Success</h1>");
		
		writer.print("<a href='ProfileServlet'>Profile</a>");
		Cookie ck=new Cookie("username", username);
		resp.addCookie(ck);
	}else {
		writer.print("<h1>sorry,username or password error!");
		
		req.getRequestDispatcher("link.html").include(req, resp);
	}
}
}
