package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.client.AppCOnfig;
import com.example.demo.dto.Posts;
import com.example.demo.dto.Response;
import com.example.demo.dto.Users;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApiService {

	@Autowired
	private final AppCOnfig appCOnfig;
	
	public List<Users> getusers(){
		return appCOnfig.getUser();
	}
	
	public List<Posts> getPosts(){
		return appCOnfig.getposts();
	}
	
	public List<Response> getResponse(){
		List<Users> users=appCOnfig.getUser();
		List<Posts> posts=appCOnfig.getposts();
		
		return users.stream().map(user->{
			List<Posts> userposts=posts.stream().filter(p->p.getUserId().equals(user.getId()))
					.collect(Collectors.toList());
			
			return new Response(user.getId(),user,userposts);
		}).collect(Collectors.toList());
	}
	
	 // ✅ Get Response for a specific user id
    public Response getResponseById(Integer id) {
        Users user = appCOnfig.getUser().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (user == null) {
            return null; // or throw exception if user not found
        }

        List<Posts> userPosts = appCOnfig.getposts().stream()
                .filter(p -> p.getUserId().equals(id))
                .collect(Collectors.toList());

        return new Response(id, user, userPosts);
    }
}
