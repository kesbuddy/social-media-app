package com.hash.restful_web_service.rest_workings.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hash.restful_web_service.rest_workings.user.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	
}
