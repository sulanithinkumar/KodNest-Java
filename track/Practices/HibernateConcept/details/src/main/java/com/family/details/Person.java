package com.family.details;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;


// Table Declaration
@Entity
@Table(name = "details")
public class Person {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@Column(name = "name", length = 50, nullable = false)
	String name;
	
	@Column(name = "sex", length = 10, nullable = false)
	String gender;
	
	@Column
	int age;
	@Column
	String profession;
	
	
	Person(String name, String gender, int age, String profession) {
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.profession = profession;
	}

}
