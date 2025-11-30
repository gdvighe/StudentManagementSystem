package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("*******Student Managment System**************");
		System.out.println("*************Welcome************");

		Student s1;
		s1 = new Student("Garry", 22, "S-1");
		s1.enrollCourse("java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("DEVOPS");
	//	s1.enrollCourse("C#");
		System.out.println(s1);
		s1.printStudentInfo();

		Student s2;
		s2 = new Student("VISHU", 23, "S-8");
		s2.enrollCourse("java");
		System.out.println(s2);
		s2.printStudentInfo();

		Student s3;
		s3 = new Student("Ritu", 25, "S-9");
		s3.enrollCourse("DSA");
		System.out.println(s3);
		s3.printStudentInfo();

	}

}
