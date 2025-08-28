
package Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Model.StudentEntity;

public class StudentDao {
	
	public static final String DBURL="jdbc:mysql://localhost:3306/employee_details";
	public static final String USERNAME="root";
	public static final String PASSWORD="root";
	
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection = DriverManager.getConnection(DBURL,USERNAME,PASSWORD);
		return connection;
	}

	public int insert(StudentEntity student) throws ClassNotFoundException, SQLException {
		Connection connection = StudentDao.getConnection();
		PreparedStatement statement = connection.prepareStatement("insert into student (Student_name,Student_email,Student_age) values(?,?,?)");
		statement.setString(1, student.getStd_name());
		statement.setString(2, student.getStd_email());
		statement.setInt(3, student.getStd_age());
		int result = statement.executeUpdate();
		return result;	
	}
  
	public List<StudentEntity> displayall(StudentEntity student) throws ClassNotFoundException, SQLException{
		List<StudentEntity> list=new ArrayList<StudentEntity>();
		Connection connection = StudentDao.getConnection();
		PreparedStatement statement = connection.prepareStatement("select * from student");
		ResultSet resultSet = statement.executeQuery();
		while(resultSet.next()) {
			StudentEntity s=new StudentEntity();
			s.setStd_id(resultSet.getInt(1));
			s.setStd_name(resultSet.getString(2));
			s.setStd_email(resultSet.getString(3));
			s.setStd_age(resultSet.getInt(4));
			list.add(s);
//			System.out.println(list);
		}
		return list;
	}

	public int delete(int id) throws ClassNotFoundException, SQLException {
		Connection connection = StudentDao.getConnection();
		PreparedStatement statement = connection.prepareStatement("delete from student where Student_id=?");
		statement.setInt(1, id);
		int delete = statement.executeUpdate();
		return delete;
		
	}
   
	
	public int update (StudentEntity student) throws ClassNotFoundException, SQLException {
		Connection connection = StudentDao.getConnection();
		PreparedStatement statement = connection.prepareStatement("update student set Student_name=?,Student_email=?,Student_age=? where Student_id=?");
		statement.setString(1, student.getStd_name());
		statement.setString(2, student.getStd_email());
		statement.setInt(3, student.getStd_age());
		statement.setInt(4, student.getStd_id());
		int executeUpdate = statement.executeUpdate();
		return executeUpdate;
	}
}
