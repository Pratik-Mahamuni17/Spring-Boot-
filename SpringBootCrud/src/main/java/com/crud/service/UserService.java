package com.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.crud.entities.User;
import com.crud.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userrepository;

	@Transactional
	public String addUser(User user) {
		userrepository.save(user);
		return "User Inserted Successfully!!!";
	}

	public List<User> findAllUsersHql() {
		return userrepository.findAllUsersHql();
	}

	public List<User> findByNameHql(String name) {
		return userrepository.findByNameHql(name);
	}

	public void deleteByEmailHql(String email) {
		userrepository.deleteByEmailHql(email);
	}

}
