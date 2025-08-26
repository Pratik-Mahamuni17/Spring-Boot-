package com.crud.service;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.entities.Student;
import com.crud.repository.StudentDao;

@Service
public class StudentService {
	
	@Autowired
	StudentDao dao;
	
	public String addStudent(Student s) {
		String msg = dao.addStudent(s);
		if(Objects.isNull(msg)) {
			msg = "Unable to Insert Data!!!";
		}
		return msg;
	}
	
	public String updateStudent(Student s,int id) {
		String msg = dao.updateStudent(s,id);
		if(Objects.isNull(msg)) {
			msg = "Unable to Update!!!";
		}
		return msg;
	}
	
	public Student getStudentById(int id) {
		Student student = dao.getStudentById(id);
		return student;
	}
	
	public String deleteStudent(int id) {
		String msg = dao.deleteStudent(id);
		if(Objects.isNull(msg)) {
			msg = "Failed To Delete!!!";
			
		}
		return msg;
	}

}
