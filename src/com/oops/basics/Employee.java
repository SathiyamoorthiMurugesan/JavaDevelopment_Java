package com.oops.basics;

public class Employee {
	
	String employeeName;
	double employeeSalary;

	public static void main(String[] args) {
		Employee employee = new Employee();
		
		System.out.println("name :"+employee.employeeName +"and employee salary :"+employee.employeeSalary);
		
		employee.employeeName = "Sathya";
		employee.employeeSalary = 20000;
		
		System.out.println("name :"+employee.employeeName +"and employee salary :"+employee.employeeSalary);

	}

}
