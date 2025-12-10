package com.kodnest.hibernate2.hibernate_second_project;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in); 
        System.out.println( "Enter the name, marks, email" );
        Student student = new Student(sc.next(), sc.nextInt(), sc.next());
        
//        Load the configuration
       Configuration configuration = new Configuration().configure("hibernate.cfg.xml");
       
//       Build the Session Factory
       SessionFactory sessionFactory = configuration.buildSessionFactory();
       
//       Open the session
       Session session = sessionFactory.openSession();
       
//       Begin a transaction
       Transaction transaction = session.beginTransaction();
       
//       Perform Operations
      session.persist(student);
    
      System.out.println(student.toString());
      
//      Commit Transaction
      transaction.commit();
      
      session.close();
      sessionFactory.close();
    }
}
