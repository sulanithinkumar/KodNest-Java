package com.college.JDBCProblems;

class Address {
	int addId;
	int houseNum;
	String colony;
	String village;
	String district;
	String state;
	String country;
	
	Address(int addId, int houseNum, String colony, String village, String district, String state, String country) {
		super();
		this.addId = addId;
		this.houseNum = houseNum;
		this.colony = colony;
		this.village = village;
		this.district = district;
		this.state = state;
		this.country = country;
	}

	int getAddId() {
		return addId;
	}

	int getHouseNum() {
		return houseNum;
	}

	String getColony() {
		return colony;
	}

	String getVillage() {
		return village;
	}

	String getDistrict() {
		return district;
	}

	String getState() {
		return state;
	}

	String getCountry() {
		return country;
	}

	@Override
	public String toString() {
		return addId + " " + houseNum + " " + colony + " " + village + " " 
				+ district + " " + state + " " + country;
	}
	
	
	
	
	
	

}
