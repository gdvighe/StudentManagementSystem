package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentid;
	private List<String> courses;

	public Student(String name, int age, String studentid) {
		super();
		if (validateAge(age) && validateName(name)) {
			this.name = name;
			this.age = age;
			this.studentid = studentid;
			courses = new ArrayList<String>(); // Intiallizations of courses
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
		if (!courses.contains(course)) {
			courses.add(course);
			System.out.println("Student is enrolled to"  + course +  "Successfully!!");

		} else {

			System.err.println("Student is alredy enrolled to the course" + course);

		}
	}
	}
	public void printStudentInfo() {
		System.out.println("======= Student Information =======");
		System.out.println("Student Name:" + name);
		System.out.println("Student age:" + age);
		System.out.println("Student id:" + studentid);
		System.out.println("Enrolled for:" + courses);

	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentid=" + studentid + ", courses=" + courses + "]";
	}

	// validation method
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age !!! Student age between 19 and 35");
			return false;

		}
	}

	public boolean validateName(String name) {
		// Kajal KAJAL kajal kaJAL Talreja
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);

		if (nameMatcher.matches()) {
			return true;

		} else {
			System.err.println("Invalid name !!! enter only alphabets");
			return false;
		}
	}

	/*
	 * public boolean validatestudentid(String studentid) { String studentidRegex =
	 * "S-[1-9]+$"; Pattern studentidPattern = Pattern.compile(studentidRegex);
	 * Matcher studentidMatcher = studentidPattern.matcher(studentidRegex); if
	 * (studentidMatcher.matches()) { return true; } else {
	 * System.err.println("Invalid student id !!!! use format S-123");
	 * 
	 * } return false; }
	 */
	
	
	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java")||(course.equalsIgnoreCase("DSA")||(course.equalsIgnoreCase("DEVOPS")))){
		return true ;	
		}
		else {
			System.err.println("Invalid course  name !!! please select course from list [JAVA,DSA,DEVOPS]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentid() {
		return studentid;
	}

	public List<String> getCourses() {
		return courses;
	}
	
	
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
