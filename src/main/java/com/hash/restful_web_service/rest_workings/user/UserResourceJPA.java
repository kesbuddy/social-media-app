package com.hash.restful_web_service.rest_workings.user;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.hash.restful_web_service.rest_workings.jpa.PostRepository;
import com.hash.restful_web_service.rest_workings.jpa.UserRepository;

import jakarta.validation.Valid;

@RestController
public class UserResourceJPA {
	
private UserDaoService service;

private UserRepository repository;
private PostRepository postRepository;
	
	//constructor injection
	public UserResourceJPA(UserDaoService service, UserRepository repository, PostRepository postRepository) {
		this.service = service;
		this.repository = repository;
		this.postRepository = postRepository;
	}
	
	//GET /users ---- retreiving details of all users
	@GetMapping("/jpa/users")
	public List<User> retrieveAllUsers(){
		return repository.findAll();
	}
	
	@GetMapping("/jpa/users/{ids}")
	public Optional<User> retrieveSingleUser(@PathVariable int ids){
		Optional<User> user =  repository.findById(ids);
		if(user.isEmpty()) {
			throw new UserNotFoundException("id : " + ids);
		}
		return user;
	}
	
	@DeleteMapping("/jpa/users/{ids}")
	public void deleteSingleUser(@PathVariable int ids){
		repository.deleteById(ids);
	}
	
	@GetMapping("/jpa/users/{ids}/posts")
	public List<Post> retreievePostsForUser(@PathVariable int ids){
		Optional<User> user =  repository.findById(ids);
		if(user.isEmpty()) {
			throw new UserNotFoundException("id : " + ids);
		}
		return user.get().getPosts();
	}
	
	//save
	@PostMapping("/jpa/users")
	public void saveUser(@Valid @RequestBody User user) {
		repository.save(user);
	}
	
	@PostMapping("/jpa/users/{ids}/posts")
	public ResponseEntity<Post> createPostsForUser(@PathVariable int ids,@Valid @RequestBody Post post){
		Optional<User> user =  repository.findById(ids);
		if(user.isEmpty()) {
			throw new UserNotFoundException("id : " + ids);
		}
		post.setUser(user.get());
		Post savedPost = postRepository.save(post);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedPost.getId())
				.toUri();
		return ResponseEntity.created(location).build();
	}
}
