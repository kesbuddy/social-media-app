package com.hash.restful_web_service.rest_workings.user;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class UserResource {
	private UserDaoService service;
	
	//constructor injection
	public UserResource(UserDaoService service) {
		this.service = service;
	}
	
	//GET /users ---- retreiving details of all users
	@GetMapping("/users")
	public List<User> retrieveAllUsers(){
		return service.findAll();
	}
	
	@GetMapping("/users/{ids}")
	public User retrieveSingleUser(@PathVariable int ids){
		User user =  service.getOneUser(ids);
		if(user == null) {
			throw new UserNotFoundException("id : " + ids);
		}
		return user;
	}
	
	@DeleteMapping("/users/{ids}")
	public String deleteSingleUser(@PathVariable int ids){
		return service.deleteOneUser(ids);
	}
	
	//save
	@PostMapping("/users")
	public String saveUser(@Valid @RequestBody User user) {
		return service.save(user);
	}

}
