package com.college.gates;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int sNo;
	@Column(name="DepartmentId", nullable = false)
	int depId;
	@Column(name="DepartmentName", length = 50, nullable = false)
	String depName;
	@Column(name="DepartmentHead", length = 50)
	String depHead;
	@Column(name="DepartmentLocation", length = 50)
	String location;
	@Column(name="DepartmentSize", nullable = false)
	int depSize;
	
	Department(int depId, String depName, String depHead, String location, int depSize) {
		super();
		this.depId = depId;
		this.depName = depName;
		this.depHead = depHead;
		this.location = location;
		this.depSize = depSize;
	}
	
	

}
