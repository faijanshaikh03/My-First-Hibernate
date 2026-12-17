
package com.upgrad.MyFirstHibernate;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


import com.upgrad.MyFirstHibernate.entity.Employee;

/**
 * Hello world!
 */
public class App2 {
    public static void main(String[] args) {
    	Configuration cfg=new Configuration();
//    	cfg.configure("hibernate.cfg.xml");
    	cfg.configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
//    	System.out.println(factory.isClosed());
    	Session session=factory.openSession();
    	Transaction tx=session.beginTransaction();
    	
    	Employee e1=new Employee("Chris",60000.0);
    	Employee e2=new Employee("Davis",90000.0);
    	Employee e3=new Employee("Elcid",80000.0);
    	
    	List<Employee> employees = new ArrayList<Employee>();
    	
    	employees.add(e1);
     	employees.add(e2);
     	employees.add(e3);
    	
     	for(Employee e:employees) {
     		session.save(e);
     	}
    	tx.commit();
    	session.close();
    	
    }
}
