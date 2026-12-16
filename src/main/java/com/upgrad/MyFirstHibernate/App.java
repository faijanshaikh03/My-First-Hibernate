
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
    	
    	Employee e1=new Employee(103,"Virat",10000.0);
    	
    	session.save(e1);
    	tx.commit();
    	
    	session.close();
    	
    }
}
