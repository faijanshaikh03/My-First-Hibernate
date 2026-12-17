
package com.upgrad.MyFirstHibernate;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


import com.upgrad.MyFirstHibernate.entity.Employee;

/**
 * Hello world!
 */
public class AppForLoad2 {
    public static void main(String[] args) {
    	Configuration cfg=new Configuration();
//    	cfg.configure("hibernate.cfg.xml");
    	cfg.configure();
    	SessionFactory factory=cfg.buildSessionFactory();
    	    	
//    	System.out.println(factory.isClosed());
    	Session session=factory.openSession();
    	
    	Employee emp1 = session.load(Employee.class, 22);
    	System.out.println("Hii");
    	System.out.println(emp1.getEmpId());
    	System.out.println("By");
    	System.out.println(emp1.getEmpName());
    	session.close();
    	
    }
}
