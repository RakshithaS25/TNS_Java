package com.tnsif.scannerprogram;

import java.util.Scanner;
//demo for scanner class
public class StudentDetails {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	System.out.println("enter student name");
	String name=sc.nextLine();
	
	System.out.println("enter the rollnumber");
	int rollno=sc.nextInt();
	
	System.out.println("enter student Age :");
	int age=sc.nextInt();
	
	System.out.println("name :"+name);
	System.out.println("rollno :"+rollno);
	System.out.println("Age :"+age);
	sc.close();
}
}

