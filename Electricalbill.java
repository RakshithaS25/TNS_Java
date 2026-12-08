package com.tnsif.scannerprogram;

import java.util.Scanner;
public class Electricalbill {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in); //to read input from users
	System.out.println("Enter customer name :");
	String name=sc.nextLine();
	System.out.println("enter Units Consumed :");
	int units=sc.nextInt();
	double bill;   	
	if(units<=100) {
		bill=units*2;
	}
	else if(units<=200) {
		bill=(100*2)+(units-100)*3;
	}
	else {
		bill=(100*2)+(100*3)+(units-200)*5;
	}
	System.out.println("\n----Electricity Bill---");
	System.out.println("Customer name :"+name);
	System.out.println("units consumed : "+units);
	System.out.println("Total bill : "+bill);
	sc.close();
}
}

