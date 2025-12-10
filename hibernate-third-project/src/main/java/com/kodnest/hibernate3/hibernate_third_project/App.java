package com.kodnest.hibernate3.hibernate_third_project;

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
    	
//    	Step1 and Step2
    	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
//    	Step3
    	Session session = sessionFactory.openSession();
    	
//    	Step4
    	Transaction transaction =  session.beginTransaction();
    
//    	Step5
    	System.out.println("Enter the Id of Student to delete.");
    	int deletion_Id = sc.nextInt();
    	Student delete_student = session.get(Student.class, deletion_Id);
    
    	if (delete_student != null) {
    		session.remove(delete_student);
    		System.out.println();
    		System.out.println("Student with Id " + deletion_Id + " deleted sucessully.");
    	} else {
    		System.out.println();
    		System.out.println("Student with " + deletion_Id + " does not exist");
    	}
    	
//    	Step6
    	transaction.commit();
    	
//    	Step7
    	session.close();
    	sessionFactory.close();
    }
}
