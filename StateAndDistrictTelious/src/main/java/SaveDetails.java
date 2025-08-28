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
@WebServlet("/saveStudent")
public class SaveDetails extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int stateid =Integer.parseInt(req.getParameter("stateid"));
	int districtid=Integer.parseInt(req.getParameter("districtid"));
	String name = req.getParameter("name");
	int age =Integer.parseInt(req.getParameter("age"));
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/food_delivery","root","root");
		PreparedStatement st=conn.prepareStatement("insert into connection (S_id,D_id,name,age) values (?,?,?,?)");
		st.setInt(1, stateid);
		st.setInt(2, districtid);
		st.setString(3, name);
		st.setInt(4, age);
		st.execute();
		resp.sendRedirect("output.jsp");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
