package Dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import Model.Patient;

public class Dao {
	
	public void insert(Patient p) {
		Configuration cfg=new Configuration();
		cfg.configure().addAnnotatedClass(Patient.class);
		SessionFactory sessionFactory = cfg.buildSessionFactory();
		Session openSession = sessionFactory.openSession();
		Transaction beginTransaction = openSession.beginTransaction();
		
		openSession.persist(p);
		beginTransaction.commit();
		openSession.close();
		sessionFactory.close();
	}

}
