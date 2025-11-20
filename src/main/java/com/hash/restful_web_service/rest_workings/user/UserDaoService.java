package com.hash.restful_web_service.rest_workings.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Component;

@Component
public class UserDaoService {
	
	private static List<User> users = new ArrayList<>();
	private static int userId = 0;
	static {
		users.add(new User(++userId, "Adam", LocalDate.now().minusYears(30)));
		users.add(new User(++userId, "Eve", LocalDate.now().minusYears(28)));
		users.add(new User(++userId, "Charlie", LocalDate.now().minusYears(23)));
	}
	
	 public List<User> findAll(){
		 return users;
	 }
	 
	 public User getOneUser(int id) {
		 Predicate<? super User> predicte = user -> user.getId() == id;
		 return users.stream().filter(predicte).findFirst().orElse(null);
	 }
		
	 public String save(User user) {
		 user.setId(++userId);
		 users.add(user);
		 return "User saved succesfully";
	 }

	 public String deleteOneUser(int ids) {
		Predicate<? super User> predicte = user -> user.getId() == ids;
		users.removeIf(predicte);
		return "User of id " + ids +  "has been removed";
	 }
}
