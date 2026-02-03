package com.google.dre.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.google.dre.entity.User;
import com.google.dre.util.UserGender;

public interface UserRepository extends JpaRepository<User, Integer> {

	@Query("select u from User u where u.gender=?1")
	List<User> findByGender(UserGender gf);

}
