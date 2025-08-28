package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import Dao.StudentDao;
import Model.StudentEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/updatestudent")
public class UpdateSuccess extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id =Integer.parseInt(req.getParameter("id")) ;
	String name = req.getParameter("name");
	String email = req.getParameter("email");
	int age = Integer.parseInt(req.getParameter("age"));
	StudentEntity student = new StudentEntity( id,name, email, age);
	
	StudentDao dao=new StudentDao();
	 try {
		int update=dao.update(student);
		if(update>0) {
			StudentEntity stu=new StudentEntity();
			List<StudentEntity> displayall = dao.displayall(stu);
			req.setAttribute("studentlist", displayall);
			req.getRequestDispatcher("success.jsp").forward(req, resp);
		}
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
