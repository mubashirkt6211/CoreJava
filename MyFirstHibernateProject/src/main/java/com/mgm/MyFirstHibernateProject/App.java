package com.mgm.MyFirstHibernateProject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.mgm.MyFirstHibernateProject.entity.Product;

/**
 * Hello world!
 *
 */
public class App 
{
    @SuppressWarnings("deprecation")
	public static void main( String[] args )
    {
    	Product p=new Product("pen",10);
       Configuration cfg=new Configuration();
       cfg.configure();
       SessionFactory sessionFactory = cfg.buildSessionFactory();
      
       Session openSession = sessionFactory.openSession();
       //no need to use this when we are fetching
       Transaction beginTransaction = openSession.beginTransaction();
       
//       openSession.persist(p);
//       Product product = openSession.get(Product.class, 1);
//       product.setProductName("Hello");
//       product.setProductPrice(349);
//       System.out.println(product);
       
//       Product product2 = openSession.get(Product.class, 102); 
//       openSession.remove(product2);
       Product product = openSession.load(Product.class, 4);
       System.out.println(product);
      
       
       //this also
       beginTransaction.commit();
       openSession.close();
       sessionFactory.close();
       
    }
}
