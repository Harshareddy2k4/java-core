package com.streamapis;

import java.util.Arrays;
import java.util.List;
class Emp7{
	int id;
	String name;
	int sal;
	public Emp7(int id, String name, int sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	
	public String toString() {
		return id + " " + name + " " + sal;
	}
	
}

public class Skip4 {

	public static void main(String[] args) {
		List<Emp7> empdata = Arrays.asList(
				 new Emp7(1, "Harsha", 30000),
		            new Emp7(2, "Ravi", 35000),
		            new Emp7(3, "Kiran", 40000),
		            new Emp7(4, "Rahul", 45000),
		            new Emp7(5, "Arjun", 50000));
		empdata.stream().skip(2)
		.forEach(System.out::println);

	}

}
