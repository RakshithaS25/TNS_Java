package com.tnsif.encapsulationdemo;

//demo for encapsulation
class Test{
private String name; //data members or variable
private int age;
public void displaydetails(){//member function or method
	name="rahul";
	age=8;	
	System.out.println("Name :"+ name);
	System.out.println("Age :"+ age);
}
}
public class Student {
	public static void main(String[] args) {
		Test t=new Test();
		t.displaydetails();		
		}
	}
