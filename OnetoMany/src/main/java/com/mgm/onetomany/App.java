package com.mgm.onetomany;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.mgm.onetomany.entity.Answers;
import com.mgm.onetomany.entity.Questions;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	
    	Answers ans=new Answers();
    	ans.setAnswer("OOP stand for object oriented programming paragigam ");
    	
    	Answers ans1=new Answers();
    	ans1.setAnswer("Abstraction,encapsulation,inheritence,polymorphism");
    	
    	List<Answers> list=new ArrayList<Answers>();
    	list.add(ans);
    	list.add(ans1);
    	
    	Questions que=new Questions();
    	que.setQuestion("What is OOP ?");
    	que.setAnswer(list);
    	
    	ans.setQuestion(que);
    	ans1.setQuestion(que);
    	
    	
       Configuration cfg=new Configuration();
       cfg.configure().addAnnotatedClass(Questions.class).addAnnotatedClass(Answers.class);
       SessionFactory sessionFactory = cfg.buildSessionFactory();
       Session openSession = sessionFactory.openSession();
       Transaction beginTransaction = openSession.beginTransaction();
       
//       openSession.persist(ans);
//       openSession.persist(ans1);
//       openSession.persist(que);
//       
       Questions questions = openSession.get(Questions.class, 2);
       System.out.println(questions.getqId()+" "+questions.getQuestion());
//       System.out.println(questions.getQuestion());
//       System.out.println(questions.getAnswer());
       
       
       
       beginTransaction.commit();
       openSession.close();
       sessionFactory.close();
       
       
    }
}
