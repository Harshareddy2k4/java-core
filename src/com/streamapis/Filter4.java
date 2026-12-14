package com.streamapis;
//Stream Api's -> filter() exampleF

import java.util.Arrays;
import java.util.List;
class Employee{
	String name;
	int sal;
	Employee(String name,int sal){
		this.name = name;
		this.sal= sal;
	}
}
public class Filter4 {

	public static void main(String[] args) {
		List<Employee> empsal = Arrays.asList(
				new Employee ("Harsha",1000000),
				new Employee("Karthik",360000),
				new Employee("Bhargav",548000)
				);
		empsal.stream().filter(s->s.sal>600000)
		.forEach(e->System.out.println(e.name));
	}

}
