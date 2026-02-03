package com.google.dre.entity;

import java.util.List;

import com.google.dre.util.UserGender;
import com.google.dre.util.UserStatus;

import lombok.Data;

@Data
public class MatchingUser {
	private int id;
	private String name;
	private String email;
	private long phone;
	private String password;

	private int age;
	private UserGender gender;
	private UserStatus status;
	private List<String> intrests;

	private int ageDiffrence;
	private int mic;
}
