package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	private static List<Student> studentList;

	private static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("*******Student Managment System**************");
		System.out.println("*************Welcome************");
		studentList = new ArrayList<Student>();
		// Read input from terminal/console
		scanner = new Scanner(System.in);
		System.out.println("Select an option");
		System.out.println("1.Register a student");
		System.out.println("2. Find a student with studentid");
		System.out.println("3 List all student Information");
		System.out.println("4 List student with sorted ordered.");
		System.out.println("5 Exit");

		int option = scanner.nextInt(); // If you want to read the input in Integer format you will use the nextInt()
		
		switch(option) {
		case 1 :
			enrollStudent(scanner);
			break;
		case 2 : 
			findstudentByID(scanner);
			break;
		case 3 :
			printAllStudentData(scanner);
			break;
		case 4 :
			sortByName();
			break;
		case 5:
			exit();
			break;
			
		default :	System.out.println("Invalid option selected.... enter between 1 to 5");
		}

	}

	private static void exit() {
		// TODO Auto-generated method stub
		
	}

	private static void printAllStudentData(Scanner scanner2) {
		// TODO Auto-generated method stub
		
	}

	private static void findstudentByID(Scanner scanner2) {
		// TODO Auto-generated method stub
		
	}

	private static void enrollStudent(Scanner scanner2) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter the student name");
		String studentName = scanner2.next();
		
		System.out.println("Enter the student age");
		int studentage = scanner2.nextInt();
		
		System.out.println("Enter the studentid");
		String studentid = scanner2.next();
		
		Student newstudent= new Student(studentName, studentage, studentid);
		studentList.add(newstudent);
		System.out.println("Student added Successfully into the LMS");
		
		System.out.println("Enter the Course");
		String courseName = scanner2.next();
		
		newstudent.enrollCourse(courseName);
		
		System.out.println("Enrolled to the Course");
	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());// lambda
																										// expression :
																										// use to reduce
																										// the code
																										// little bit
																										// concise

		/*
		 * new Comparator<Student>() {
		 * 
		 * @Override public int compare(Student o1, Student o2) { // TODO Auto-generated
		 * method stub return o1.getName().compareTo(o2.getName());//lexographically }
		 * 
		 * };
		 */
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findstudentByID(String studentid) {
		Student result = null;
		try {
			result = studentList.stream().filter(x -> x.getStudentid().equalsIgnoreCase(studentid)).findFirst()
					.orElseThrow(() -> new RuntimeException("No data found"));
		} catch (RuntimeException e) {
			System.err.println("Student with Id " + studentid + " not found");
		}
		return result;
	}

}
