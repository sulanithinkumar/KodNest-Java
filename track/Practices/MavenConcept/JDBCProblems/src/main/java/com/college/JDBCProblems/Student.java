package com.college.JDBCProblems;

class Student {
	int id;
	String name;
	int age;
	String gender;
	String college;
	Address addId;
	
	Student(int id, String name, int age, String gender, String college, Address addId) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.college = college;
		this.addId = addId;
	}

	int getId() {
		return id;
	}

	String getName() {
		return name;
	}

	int getAge() {
		return age;
	}

	String getGender() {
		return gender;
	}

	String getCollege() {
		return college;
	}

	Address getAddId() {
		return addId;
	}
	
	@Override
	public String toString() {
		return id + " " + name + " " + age + " " + gender + " " + college + " " + addId;
	}
	
	
	
	
	
	
	
	
	

}
