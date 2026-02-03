package com.google.dre.entity;

import java.util.List;

import com.google.dre.util.UserGender;
import com.google.dre.util.UserStatus;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String email;
	private long phone;
	private String password;
	
	private int age;
	private UserGender gender; // enum   -->  MALE, FEMALE, OTHRES;
	private UserStatus status = UserStatus.ACTIVE; //  enum  -->  ACTIVE, IN_ACTIVE;
	@ElementCollection
	private List<String> intrests;

}
