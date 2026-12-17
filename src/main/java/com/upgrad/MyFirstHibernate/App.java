
package com.upgrad.MyFirstHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.upgrad.MyFirstHibernate.entity.Employee;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Configuration cfg=new Configuration();
//    	cfg.configure("hibernate.cfg.xml");
    	cfg.configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
//    	System.out.println(factory.isClosed());
    	Session session=factory.openSession();
    	Transaction tx=session.beginTransaction();
    	
    	Employee e1=new Employee(101,"John",20000.0);
    	Employee e2=new Employee(102,"Ben",40000.0);
    	Employee e3=new Employee(10,"Tom",60000.0);
    	
    	session.save(e1);
    	session.save(e2);
    	session.save(e3);
    	tx.commit();
    	
    	session.close();
    	
    }
}
