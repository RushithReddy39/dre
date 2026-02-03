package com.google.dre.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.dre.entity.MatchingUser;
import com.google.dre.entity.User;
import com.google.dre.responsestructure.ResponseStructure;
import com.google.dre.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService service;

	@PostMapping
	public ResponseStructure saveUser(@RequestBody User user) {
		return service.saveUser(user);
	}
	
	@GetMapping("/best-match/{id}/{top}")
	public ResponseStructure<List<MatchingUser>> bestMatch(@PathVariable int id, @PathVariable int top){
		return service.bestMatch(id,top);
	}
	
}
