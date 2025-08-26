package com.crud.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.crud.entities.Vehicle;

@Repository
public class VehicleDao {
	
	@Autowired
	SessionFactory factory;
	
	public void addEmployee(Vehicle v) {
		Transaction tx = null;
		try(Session session = factory.openSession()){
			tx = session.beginTransaction();
			String hql = "vehicle(name,model)values(:name,:model)";
			MutationQuery query = session.createNativeMutationQuery(hql);
			
		}
	}

}
