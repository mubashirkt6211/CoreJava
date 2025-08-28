package Contoller;

import java.io.IOException;

import Dao.Dao;
import Model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Register")
public class RegisterPatient extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	String name = req.getParameter("name");
	int age =Integer.parseInt(req.getParameter("age")) ;
	String symptoms = req.getParameter("symptoms");
	String urgency = req.getParameter("urgancy");
	
	Patient p=new Patient(name, age, symptoms, urgency);
	Dao d=new Dao();
	d.insert(p);
	
}
}
