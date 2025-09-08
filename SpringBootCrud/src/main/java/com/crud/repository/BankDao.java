package com.crud.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.crud.entities.Bank;

@Repository
public class BankDao {

	@Autowired
	SessionFactory factory;

	public String addBank(Bank b) {
		String msg = "";
		Transaction tx = null;
		try (Session session = factory.openSession()) {
			tx = session.beginTransaction();
			session.persist(b);
			tx.commit();
			msg = "Bank Added...";
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			msg = "failed to add";
		}
		return msg;
	}

	public String updateBankById(Bank b, int id) {
		String msg = "";
		Transaction tx = null;

		try (Session session = factory.openSession()) {
			tx = session.beginTransaction();
			Bank bank = session.get(Bank.class, id);
			bank.setName(b.getName());
			bank.setAddress(b.getAddress());
			bank.setBranch(b.getBranch());
			bank.setPhNo(b.getPhNo());
			session.merge(bank);
			tx.commit();
			msg = "Bank Updated...";
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			msg = "failed to update";
		}
		return msg;
	}

	public String deleteById(int id) {
	    String msg = "";
	    Transaction tx = null;

	    try (Session session = factory.openSession()) {
	        tx = session.beginTransaction();
	        
	        Bank b = session.get(Bank.class, id);
	        if (b != null) {
	            session.remove(b);
	            msg = "Bank Deleted with ID: " + id;
	        } else {
	            msg = "Bank not found for ID: " + id;
	        }

	        tx.commit();
	    } catch (Exception e) {
	        if (tx != null) tx.rollback();
	        e.printStackTrace();
	        msg = "Exception occurred while deleting bank";
	    }

	    return msg;
	}

}
