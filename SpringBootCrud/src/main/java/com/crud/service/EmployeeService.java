package com.crud.service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.entities.Employee;
import com.crud.repository.EmployeeDao;

@Service
public class EmployeeService {

	@Autowired
	EmployeeDao dao;

	public String addEmployee(Employee e) {
		String msg = dao.addEmployee(e);
		if (Objects.isNull(msg)) {
			msg = "Data is not Inserted...";
		}
		return msg;
	}

	public Employee getEmployeeById(int id) {
		return dao.getEmployeeById(id);
	}

	public String updateEmployee(Employee e, int id) {
		return dao.updateEmployee(e, id);
	}
	
	public String deleteEmployee(int id) {
		return dao.deleteEmployee(id);		
	}
}
