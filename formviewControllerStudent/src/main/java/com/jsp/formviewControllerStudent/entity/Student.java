package com.jsp.formviewControllerStudent.entity;

public class Student {
	
	int id;
	String name;
	int age;
	String gender;
	
	
	public Student(int id, String name, int age, String gender) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
	}


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", gender=" + gender + "]";
	}
	
	

}
