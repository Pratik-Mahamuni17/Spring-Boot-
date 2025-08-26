package com.crud.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.crud.entities.Student;

@Repository
public class StudentDao {
	
	@Autowired
	SessionFactory factory;
	
	public String addStudent(Student s) {
		String msg ;
		Transaction tx = null;
		
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			session.persist(s);
			tx.commit();
			msg = "Student Inserted Successfully!!!";
		}catch (Exception e) {
			if(tx != null) tx.rollback();
			msg = "Student Not Inserted!!!";
		}
		return msg;
	}
	
	public String updateStudent(Student s,int id) {
		String msg ;
		Transaction tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			Student student = session.get(Student.class,id);
			if(student != null) {
				student.setName(s.getName());
				student.setAddress(s.getAddress());
				student.setSchool(s.getSchool());
				session.merge(s);
				
				msg = "Student Updated Successfully!!!";
			}else {
				msg = "Student Not Found";
			}
			tx.commit();
		}catch (Exception e) {
			if(tx != null) tx.rollback();
			msg = "Student Not Updated!!!";
		}
		return msg;
	}
	
	public Student getStudentById(int id) {
		Student student= null;
		try(Session session = factory.openSession()){
			student = session.get(Student.class, id);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return student;
	}
	
	public String deleteStudent(int id) {
		Student student;
		String msg ;
		Transaction tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			student = session.get(Student.class,id);
			if(student != null) {
				session.remove(student);
				msg = "Student Data deleted successfully...";
			}else {
				msg = "Student Data Not Found...";
			}
		tx.commit();
		}catch (Exception e) {
			if(tx != null) tx.rollback();
			msg = "Failed To Delete...";
		}
		return msg;
	}

}
