 package com.crud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.crud.entities.User;

public interface UserRepository extends JpaRepository<User,Integer>{
	//hql to get all users
	@Query("From User")
	List<User> findAllUsersHql();
	
	@Query("from User u where u.name = :name")
	List<User> findByNameHql(@Param("name") String name);
	
	@Modifying
	@Transactional
	@Query("Delete from User u where u.email = :email")
	void deleteByEmailHql(@Param("email") String email);
	
}
