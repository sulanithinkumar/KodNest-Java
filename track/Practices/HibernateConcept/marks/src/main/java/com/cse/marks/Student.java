package com.cse.marks;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
@Table(name="marks")

public class Student {
	
	@Id
	int std_id;
	
	@Column(name="std_name")
	String name;
	@Column(name="subject1")
	String s1;
	@Column(name="marks1")
	double m1;
	@Column(name="subject2")
	String s2;
	@Column(name="marks2")
	double m2;
	@Column(name="subject3")
	String s3;
	@Column(name="marks3")
	double m3;
	
	Student(int id, String name, String s1, double m1, String s2, double m2, String s3, double m3) {
		super();
		std_id = id;
		this.name = name;
		this.s1 = s1;
		this.m1 = m1;
		this.s2 = s2;
		this.m2 = m2;
		this.s3 = s3;
		this.m3 = m3;
	}
	
	

}
