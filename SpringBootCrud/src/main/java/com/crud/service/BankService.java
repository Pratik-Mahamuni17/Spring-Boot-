package com.crud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.entities.Bank;
import com.crud.repository.BankDao;

@Service
public class BankService {
	
	@Autowired
	BankDao dao;
	
	public String addBank(Bank b) {
		return dao.addBank(b);
	}
	
	public String updateBankById(Bank b,int id) {
		return dao.updateBankById(b, id);
	}
	
	public String deleteBankById(int id) {
		return dao.deleteById(id);
	}
	
}
