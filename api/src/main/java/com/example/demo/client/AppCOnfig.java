package com.example.demo.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.dto.Posts;
import com.example.demo.dto.Response;
import com.example.demo.dto.Users;

@FeignClient(name="jsondata",url="https://jsonplaceholder.typicode.com" )
public interface AppCOnfig {
	
	@GetMapping("/users")
	List<Users> getUser();
	
	@GetMapping("/posts")
	List<Posts> getposts();
	
}
