package com.task3;

public class Main_Class {

	
	public static void main(String[] args) {
		
		Employee e= new Employee();
		e.setEmp_Name("Samarth");
		e.setSalary(50000);
		
		
		System.out.println("Employee Name is : " +(e.getEmp_Name()));
		System.out.println("Employee Salary is : "+(e.getSalary()));
	}
	
	
	
	
}
