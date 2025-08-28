package qis;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/save")
public class playerdata extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		int age =Integer.parseInt(req.getParameter("age")) ;
		int playerid =Integer.parseInt(req.getParameter("playerid")) ;
		int countryid =Integer.parseInt(req.getParameter("coutryid")) ;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/telious","root","root");
			PreparedStatement st=conn.prepareStatement("insert into playerconnection (name,age,emp_id,cou_id) values(?,?,?,?)");
			st.setString(1, name);
			st.setInt(2, age);
			st.setInt(3, playerid);
			st.setInt(4, countryid);
			st.execute();
			resp.sendRedirect("output.jsp");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
