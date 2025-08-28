package Controller;

import java.io.IOException;
import java.io.PrintWriter;

import Model.StudentEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/update")
public class UpdateStudent extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id =Integer.parseInt(req.getParameter("id")) ;
	String name = req.getParameter("name");
	String email = req.getParameter("email");
	int age = Integer.parseInt(req.getParameter("age"));
	
	StudentEntity student=new StudentEntity(id,name, email, age);
	resp.setContentType("text/html");
	PrintWriter writer = resp.getWriter();
	writer.print("<form action='updatestudent' method='post'>"
		    + "<input type='hidden' name='id' value='" + student.getStd_id() + "'/> <br><br>" 
		    + "<label>Enter your New Name:</label>"
		    + "<input type='text' name='name' value='" + student.getStd_name() + "'/> <br><br>"
		    + "<label>Enter your New Email:</label>"
		    + "<input type='email' name='email' value='" + student.getStd_email() + "'/> <br><br>"
		    + "<label>Enter your New Age:</label>"
		    + "<input type='text' name='age' value='" + student.getStd_age() + "'/>"
		    + "<input type='submit' value='Update'/>"
		    + "</form>");

}
}
