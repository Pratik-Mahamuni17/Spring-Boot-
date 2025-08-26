package com.crud.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.entities.Student;
import com.crud.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	StudentService service;
	
	@PostMapping("/addstudent")
	public String addStudent(@RequestBody Student s) {
		String msg = service.addStudent(s);
		return msg ;
	}
	
	@PutMapping("/updatestudent/{id}")
	public String updateStudent(@RequestBody Student s,@PathVariable int id) {
		String msg = service.updateStudent(s, id);
		return msg ;
	}
	
	@GetMapping("/getstudentbyid/{id}")
	public Student getStudentById(@PathVariable int id ) {
		return service.getStudentById(id);
	}
	
	@DeleteMapping("/deletestudent/{id}")
	public String deleteStudent(@PathVariable int id) {
		return service.deleteStudent(id);
	}

}
