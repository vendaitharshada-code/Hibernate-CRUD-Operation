package com.Dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.Student;

public class StudentDao {
	public void insertData() {
		Configuration cfg=new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session ss=sf.openSession();
		Transaction tr=ss.beginTransaction();
		
		
		Student s=new Student();
		s.setRollno(145);
		s.setName("pari");
		s.setAddress("mumbai");
		s.setEmailId("pari@gmail.com");
		
		ss.persist(s);
		
		tr.commit();
		ss.close();
		System.out.println("Data is inserted...");
		
	}
	
	public void deleteData() {
		Configuration cfg=new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session ss=sf.openSession();
		Transaction tr=ss.beginTransaction();
		
		int rollno=141;
		Student s=ss.get(Student.class,rollno);
		
		
//		ss.delete(s);
		ss.remove(s);
		
		tr.commit();
		ss.close();
		
		System.out.println("Data is deleted...");
	}
	
	public void updateData() {
		Configuration cfg=new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf=cfg.buildSessionFactory();
		Session ss=sf.openSession();
		Transaction tr=ss.beginTransaction();
		
		int rollno=142;
		Student s=ss.load(Student.class,rollno);
		
		s.setName("siya");
		s.setEmailId("siya@gmail.com");
		s.setAddress("pune");
		
//		ss.update(s);
		ss.merge(s);
		System.out.println("Data is updated...");
		tr.commit();
		ss.close();
		
		
		
	}

}
