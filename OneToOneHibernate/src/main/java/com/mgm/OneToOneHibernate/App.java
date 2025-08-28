package com.mgm.OneToOneHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.mgm.OneToOneHibernate.entity.Adhar;
import com.mgm.OneToOneHibernate.entity.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//       Student st=new Student();
//       st.setStdName("neymar");
//       st.setStdAge(34);
//       Adhar a=new Adhar(345678,st);
//       st.setAdhar(a);
       Configuration cfg=new Configuration();
       cfg.configure().addAnnotatedClass(Student.class).addAnnotatedClass(Adhar.class);
       SessionFactory sessionFactory = cfg.buildSessionFactory();
       Session openSession = sessionFactory.openSession();
       Transaction beginTransaction = openSession.beginTransaction();
       
//       openSession.persist(st);
//       openSession.persist(a);
       
       Student student = openSession.get(Student.class, 1);
       System.out.println(student.getStdId()+" "+student.getStdName()+" "+student.getStdAge());
//       System.out.println(student.getAdhar().getAdharNo());
//       System.out.println(student.getAdhar());
//       
       beginTransaction.commit();
       openSession.close();
       sessionFactory.close();
    }
}
