package com.streamapis;
//sorted() in stream api's using object types
import java.util.Arrays;
import java.util.List;

public class Sort4 {

	public static void main(String[] args) {
		List<Employee> empsal = Arrays.asList(new Employee("harsha", 1000000), new Employee("vyshu", 1000000),
				new Employee("Karthik", 360000), new Employee("Bhargav", 548000));
		empsal.stream().sorted((e1, e2) -> Double.compare(e1.sal, e2.sal))
				.forEach(e -> System.out.println(e.name + " " + e.sal));

	}

}
