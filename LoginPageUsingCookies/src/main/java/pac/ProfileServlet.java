package pac;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	resp.setContentType("text/html");
	PrintWriter writer = resp.getWriter();
	
	  Cookie ck[]=req.getCookies();  
      if(ck!=null){  
       String name=ck[0].getValue();  
      if(!name.equals("")||name!=null){  
          writer.print("<b>Welcome to Profile</b>");  
          writer.print("<br>Welcome, "+name);  
          writer.print("<a href='LogoutServlet'>Logout</a>");
      }  
      }else{  
          writer.print("Please login first");  
          req.getRequestDispatcher("link.html").include(req, resp);  
      }  
}
}
