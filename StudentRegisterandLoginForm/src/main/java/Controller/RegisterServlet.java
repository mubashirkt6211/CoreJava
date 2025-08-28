package Controller;

import java.io.IOException;
import java.util.List;

import Model.Login;
import Model.StudentsFeild;
import Service.StudentMangementImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Register")
public class RegisterServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("mail");
		int age =Integer.parseInt( req.getParameter("age"));
		String place = req.getParameter("Place");
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		
	Login l=new Login(username, password);
		StudentsFeild student=new StudentsFeild(name, email, age, place, l);
		StudentMangementImpl impl=new StudentMangementImpl();
		int register = impl.register(student, l);
		if(register>0) {
			  StudentMangementImpl smi = new StudentMangementImpl();
		        List<StudentsFeild> students = smi.getAllStudents(); 

		        req.setAttribute("students", students);
		        RequestDispatcher dispatcher = req.getRequestDispatcher("display.jsp");
		        dispatcher.forward(req, resp);
	}
		}

	}


