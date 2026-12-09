package com.kodnest.firstHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter name, marks and email");
        Student s1=new Student(scan.next(),scan.nextInt(),scan.next());
        
        // Hibernate 7 steps
        
        
        // step1 - load the configuration
        Configuration configuration=new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        
        // step2 - create session factory
        SessionFactory factory=configuration.buildSessionFactory();
        
        // step3 - open session
        Session session=factory.openSession();
        
        // step4 - begin transaction
        Transaction transaction=session.beginTransaction();
        
        // step5 - perform operation
        session.persist(s1);
        
        // step6 - commit transaction
        transaction.commit();
        
        // step7 - close session and session factory
        session.close();
        factory.close();
        
        
    }
}
