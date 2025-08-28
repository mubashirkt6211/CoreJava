package Service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import Model.Login;
import Model.StudentsFeild;

public class StudentMangementImpl implements StudentMangement{

	@Override
	public int register(StudentsFeild student ,Login login) {
		 Configuration cfg=new Configuration();
	       cfg.configure().addAnnotatedClass(StudentsFeild.class).addAnnotatedClass(Login.class);
	       SessionFactory sessionFactory = cfg.buildSessionFactory();
	       Session openSession = sessionFactory.openSession();
	       Transaction beginTransaction = openSession.beginTransaction();
	       openSession.persist(login);
	       openSession.persist(student);
	       beginTransaction.commit();
	       openSession.close();
	       sessionFactory.close();
	       
		return 1;
	}

	public List<StudentsFeild> getAllStudents() {
		
		 Configuration cfg = new Configuration();
	        cfg.configure().addAnnotatedClass(StudentsFeild.class).addAnnotatedClass(Login.class);
	        SessionFactory factory = cfg.buildSessionFactory();
	        Session session = factory.openSession();

	        Query<StudentsFeild> query = session.createQuery("FROM StudentsFeild", StudentsFeild.class);
	        List<StudentsFeild> students = query.getResultList();

	        session.close();
	        factory.close();

	        return students;
	
	}

	public int deletestudent(int id) {
		 Configuration cfg = new Configuration();
	        cfg.configure().addAnnotatedClass(StudentsFeild.class).addAnnotatedClass(Login.class);
	        SessionFactory factory = cfg.buildSessionFactory();
	        Session session = factory.openSession();
	        
	        StudentsFeild studentsFeild = session.get(StudentsFeild.class,id);
	        if (studentsFeild != null) {
	            session.delete(studentsFeild);
	        }
	        session.close();
	        factory.close();
		return id;
	}
}

