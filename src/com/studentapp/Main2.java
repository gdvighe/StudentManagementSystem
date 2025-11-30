package com.studentapp;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {
	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("*******Student Managment System**************");
		System.out.println("*************Welcome************");
		studentList = new ArrayList<Student>();
		Student s1;
		s1 = new Student("Garry", 22, "S-1");
		s1.enrollCourse("java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("DEVOPS");

		Student s2;
		s2 = new Student("VISHU", 23, "S-8");
		s2.enrollCourse("java");
		s2.enrollCourse("DSA");
		System.out.println(s2);

		Student s3;
		s3 = new Student("Ritu", 25, "S-9");
		s3.enrollCourse("DSA");

		Student s4;
		s4 = new Student("Ajay", 25, "S-10");
		s4.enrollCourse("DSA");

		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		
		
		Student result = findstudentByID("S-1");
		System.out.println("Result" +result);
		sortByName();
	}

	private static void sortByName() {
		Comparator<Student>studentNameComparator= (o1,o2)->o1.getName().compareTo(o2.getName());// lambda expression : use to reduce the code little bit concise
				
				/*
				 * new Comparator<Student>() {
				 * 
				 * @Override public int compare(Student o1, Student o2) { // TODO Auto-generated
				 * method stub return o1.getName().compareTo(o2.getName());//lexographically }
				 * 
				 * };
				 */
		Collections.sort(studentList,studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findstudentByID(String studentid) {
		Student result =null ;
		try {
		result	= studentList.stream()
				.filter(x -> x.getStudentid().equalsIgnoreCase(studentid))
				.findFirst()
				.orElseThrow(() -> new RuntimeException("No data found"));
		}
		catch (RuntimeException e) {
			System.err.println("Student with Id "  +studentid+ " not found");
		}
		return result;
	}
}
