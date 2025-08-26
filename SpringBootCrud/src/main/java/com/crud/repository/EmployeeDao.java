package com.crud.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.crud.entities.Employee;

@Repository
public class EmployeeDao {
	
	@Autowired
	private SessionFactory factory;
	
	public String addEmployee(Employee e) {
		Transaction tx = null;
		try(Session session = factory.openSession();){
			tx = session.beginTransaction();
			session.persist(e);
			tx.commit();			
		}catch(Exception ex) {
			if(tx != null) {
				tx.rollback();
			}
			ex.printStackTrace();
		}
		return "Data Inserted successfully......";
	}
	
	public Employee getEmployeeById(int id) {
		Employee employee = null;
		try(Session session = factory.openSession()) {
			employee =  session.get(Employee.class, id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employee;
	}
	
	public String updateEmployee(Employee e,int id) {
		String msg;
		Transaction tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			Employee employee = session.get(Employee.class, id);
			if(employee != null) {
				employee.setName(e.getName());
				employee.setPhNo(e.getPhNo());
				employee.setEmail(e.getEmail());
				employee.setCity(e.getCity());	
				session.merge(employee);
				msg = "Employee Updated!!!";
			}else {
				msg = "Employee Not found!!!";
			}
			tx.commit();
		}catch (Exception ex) {
			if(tx != null) tx.rollback();
			msg = "Update Failed";
		}
		return msg;	
	}
	

	public String deleteEmployee(int id) {
		String msg ;
		Transaction tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			Employee employee = session.get(Employee.class, id);
			if(employee != null) {
				session.remove(employee);
				msg = "Data is Deleted";
			}else {
				msg = "Data not inserted";
			}
			
		}catch (Exception ex) {
			if(tx != null) tx.rollback();
			msg = "can't delete";
		}
		return msg;		
	}
	
}
