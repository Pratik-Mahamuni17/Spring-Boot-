package com.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.entities.Bank;
import com.crud.service.BankService;

@RestController
@RequestMapping("/bank")
public class BankController {
	
	@Autowired
	BankService service;
	
	@PostMapping("/addbank")
	public String addBank(@RequestBody Bank b) {
		return service.addBank(b);
	}
	
	@PutMapping("/updatebankbyid/{id}")
	public String updateBankById(@RequestBody Bank b,@PathVariable int id) {
		return service.updateBankById(b, id);
	}
	
	@DeleteMapping("/deletebankbyid/{id}")
	public String deleteBankById(@PathVariable int id) {
		return service.deleteBankById(id);
	}
	
	
}
