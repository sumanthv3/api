package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Posts;
import com.example.demo.dto.Response;
import com.example.demo.dto.Users;
import com.example.demo.service.ApiService;

@RestController
@RequestMapping("/api")
public class ApiController {

	@Autowired
	private ApiService apiService;
	
	@GetMapping("/users")
	public List<Users> get(){
		return apiService.getusers();
	}
	
	@GetMapping("/posts")
	public List<Posts> getposts(){
		return apiService.getPosts();
	}
	
	@GetMapping("/response")
	public List<Response> getresponse(){
		return apiService.getResponse();
	}
	
	@GetMapping("/response/{id}")
	public Response getResponse(@PathVariable int id) {
		return apiService.getResponseById(id);
	}
	
}
