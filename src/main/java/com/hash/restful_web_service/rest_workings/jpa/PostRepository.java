package com.hash.restful_web_service.rest_workings.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hash.restful_web_service.rest_workings.user.Post;

public interface PostRepository extends JpaRepository<Post, Integer>{

}
