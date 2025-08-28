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
@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		int age = Integer.parseInt(req.getParameter("age"));
		
		StudentEntity student=new StudentEntity(name, email, age);
		StudentDao dao=new StudentDao();
		 try {
			int insert=dao.insert(student);
			if(insert>0) {
				List<StudentEntity> displayall = dao.displayall(student);
				req.setAttribute("studentlist", displayall);
				req.getRequestDispatcher("success.jsp").forward(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
