package com.mgm.ManytoMany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import com.mgm.ManytoMany.entity.Courses;
import com.mgm.ManytoMany.entity.Student_course;

/**
 * Hello world!
 *
 */
public class App 
{
    @SuppressWarnings("deprecation")
	public static void main( String[] args )
    {
    	
    	Courses c=new Courses();
    	c.setCuName(".net");
    	Courses c1=new Courses();
    	c1.setCuName("Mern");
    	
    	Student_course s=new Student_course();
    	s.setStdName("rishad");
    	Student_course s1=new Student_course();
    	s1.setStdName("neymar");
    	
    	List<Student_course> student=new ArrayList<Student_course>();
    	student.add(s);
    	student.add(s1);
    	
    	List<Courses> course=new ArrayList<Courses>();
    	course.add(c);
    	course.add(c1);
    	
    	c.setStudent(student);
    	c1.setStudent(student);
    	
    	
       Configuration cfg=new Configuration();
       cfg.configure().addAnnotatedClass(Student_course.class).addAnnotatedClass(Courses.class);
       SessionFactory sessionFactory = cfg.buildSessionFactory();
       Session openSession = sessionFactory.openSession();
       Transaction beginTransaction = openSession.beginTransaction();
       
//       openSession.persist(c);
//       openSession.persist(c1);
////       
//       openSession.persist(s);
//       openSession.persist(s1);
       
//       Student_course student_course = openSession.get(Student_course.class, 1);
//       System.out.println(student_course.getStdId());
//       System.out.println(student_course.getStdName());
//       System.out.println(student_course.getCourse());
       
       
//       Query<Student_course> query = openSession.createQuery("from Student_course");
//       List<Student_course> resultList = query.getResultList();
//       resultList.stream().forEach(System.out::println);
       
//       Query<Student_course> query = openSession.createQuery("from Student_course where stdId=:id");
//       query.setParameter("id",1);
//     List<Student_course> resultList = query.getResultList();
//     resultList.stream().forEach(System.out::println);
       
//       Query<String> query = openSession.createQuery(" select stdName from Student_course where stdId=:id");
//     query.setParameter("id",1);
//   List<String> resultList = query.getResultList();
//   resultList.stream().forEach((x)->System.out.println(x));
   
//   Query<Courses> query = openSession.createQuery("select c from Student_course s join s.course c where stdId=:id");
//   query.setParameter("id",1);
// List<Courses> resultList = query.getResultList();
// resultList.stream().forEach((x)->System.out.println(x));
 
// Query<String> query = openSession.createQuery("select s.stdName from Student_course s join s.course c where cuName=:name");
// query.setParameter("name","java");
// List<String> resultList = query.list();
// System.out.println(resultList);
       
//       Query<Object []> query = openSession.createQuery("select count(s.stdId),c.cuName from Student_course s join s.course c where cuName=:name");
//       query.setParameter("name","java");
//       List<Object []> resultList = query.list();
//     for(Object [] rows :resultList) {
//    	 System.out.println("coursetakennumber="+rows[0]+" "+"coursename="+rows[1]);
//    }
//       NativeQuery query = openSession.createNativeQuery("select * from courses where cuName=?" , Courses.class);
//       
//       query.setParameter(1, "java");
//      
//       Object singleResult = query.getSingleResult();
//    	    System.out.println(singleResult);
       
       NativeQuery<Courses> query = openSession
    		    .createNativeQuery("select * from courses where cuName=?", Courses.class);
    		query.setParameter(1, "java");

    		Courses cu = query.getSingleResult();
    		System.out.println(cu);
       
       beginTransaction.commit();
       openSession.close();
       sessionFactory.close();   
    }
}
