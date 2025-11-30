package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main3 {
	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("*******Student Managment System**************");
		System.out.println("*************Welcome************");
		studentList = new ArrayList<Student>();
		//Read input from terminal/console
		Scanner scanner =new Scanner(System.in);
		System.out.println("Enter student name...........");
		String name = scanner.next(); //If you want to read the input in string format you will use the next()
		System.out.println("you have entere student name " +name);
		
		System.out.println("Enter student age...........");
		int age = scanner.nextInt();  //If you want to read the input in Integer format you will use the nextInt()
		System.out.println("you have entere student age" +age);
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
