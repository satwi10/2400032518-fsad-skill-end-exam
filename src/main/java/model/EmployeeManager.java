package model;

import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
public class EmployeeManager {
public String insertData(Employee E) throws Exception{
	
	SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	Session session=factory.openSession();
	session.getTransaction().begin();
	session.persist(E);
	session.getTransaction().commit();
	session.close();
	factory.close();
	return "new employee has been added";
}
}
