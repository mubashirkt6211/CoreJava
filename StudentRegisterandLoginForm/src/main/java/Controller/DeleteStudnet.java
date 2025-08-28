package Controller;

import java.io.IOException;
import java.util.List;

import Model.StudentsFeild;
import Service.StudentMangementImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/deletestudent")
public class DeleteStudnet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int  id =Integer.parseInt(req.getParameter("id")) ;
		
		System.out.println(id);
		
		StudentMangementImpl impl=new StudentMangementImpl();
		int deletestudent = impl.deletestudent(id);
		if(deletestudent>0) {
			 StudentMangementImpl smi = new StudentMangementImpl();
		        List<StudentsFeild> students = smi.getAllStudents(); 

		        req.setAttribute("students", students);
		        RequestDispatcher dispatcher = req.getRequestDispatcher("display.jsp");
		        dispatcher.forward(req, resp);
		}
	

}
}