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
@WebServlet("/delete")
public class DeleteStudent extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int id =Integer.parseInt(req.getParameter("id"));
	
	StudentDao dao=new StudentDao();
	 try {
		int delete=dao.delete(id);
		if(delete>0) {
			StudentEntity student=new StudentEntity();
			List<StudentEntity> displayall = dao.displayall(student);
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
