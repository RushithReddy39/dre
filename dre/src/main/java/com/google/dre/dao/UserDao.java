package com.google.dre.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.google.dre.entity.User;
import com.google.dre.repository.UserRepository;
import com.google.dre.util.UserGender;

@Repository
public class UserDao {

	@Autowired
	private UserRepository repository;

	public User saveUser(User user) {
		return repository.save(user);
	}

	public Optional<User> findUserById(int id) {
		return repository.findById(id);
	}

	public List<User> findAllUserByGender(UserGender gf) {
		return repository.findByGender(gf);
	}
	
}
