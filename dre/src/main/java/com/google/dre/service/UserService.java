package com.google.dre.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.dre.dao.UserDao;
import com.google.dre.entity.MatchingUser;
import com.google.dre.entity.User;
import com.google.dre.responsestructure.ResponseStructure;
import com.google.dre.util.SortByAgeDiffrenceAndMIC;
import com.google.dre.util.UserGender;

@Service
public class UserService {
	@Autowired
	private UserDao dao;

	public ResponseStructure saveUser(User user) {
		User savedUser = dao.saveUser(user);
		return new ResponseStructure(200, "User Saved Successfully", savedUser);
	}

	public ResponseStructure<List<MatchingUser>> bestMatch(int id, int top) {

		Optional<User> optional = dao.findUserById(id);

		if (optional.isEmpty())
			throw new RuntimeException("Invalid User id Unable to find Best Matches");

		User user = optional.get();

		UserGender gf = user.getGender().equals(UserGender.MALE) ? UserGender.FEMALE : UserGender.MALE;

		List<User> users = dao.findAllUserByGender(gf);

		List<MatchingUser> matchingUsers = new ArrayList<>();

		for (User u : users) {

			MatchingUser mu = new MatchingUser();

			mu.setId(u.getId());
			mu.setName(u.getName());
			mu.setAge(u.getAge());
			mu.setEmail(u.getEmail());
			mu.setGender(u.getGender());
			mu.setIntrests(u.getIntrests());
			mu.setPhone(u.getPhone());
			mu.setPassword(u.getPassword());
			mu.setStatus(u.getStatus());
			mu.setAgeDiffrence(Math.abs(user.getAge() - u.getAge()));
			int c = 0;
			List<String> l1 = user.getIntrests();
			List<String> l2 = u.getIntrests();

			for (String i : l1) {
				if (l2.contains(i)) {
					c++;
				}
			}
			mu.setMic(c);
			matchingUsers.add(mu);
		}

		Collections.sort(matchingUsers, new SortByAgeDiffrenceAndMIC());

		for (MatchingUser mu : matchingUsers)
			System.out.println(mu);

		List<MatchingUser> result = matchingUsers.stream().limit(top).collect(Collectors.toList());

		return new ResponseStructure<List<MatchingUser>>
		(200, "Best Matching Users Found Successfully", result);
	}
}
