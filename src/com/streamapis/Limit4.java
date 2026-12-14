package com.streamapis;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Emp4 {
	int id;
	String name;
	double salary;

	Emp4(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public String toString() {
		return id + " " + name + " " + salary;
	}
}
public class Limit4 {

	public static void main(String[] args) {
		 List<Emp4> emp = Arrays.asList(
		            new Emp4(1, "Harsha", 30000),
		            new Emp4(2, "Ravi", 40000),
		            new Emp4(3, "Kiran", 35000),
		            new Emp4(4, "Rahul", 45000),
		            new Emp4(5, "Arun", 50000)
		        );
		 emp.stream().filter(e->e.salary>30000)
		 .sorted(Comparator.comparing(e->e.salary))
		 .limit(3)
		 .forEach(System.out::println);
		

	}

}
