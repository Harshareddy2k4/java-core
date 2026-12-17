package com.streamapis;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
class Emp8{
	String name;
	List<String> skills;
	public Emp8(String name, List<String> skills) {
		super();
		this.name = name;
		this.skills = skills;
	}
	
	
}

public class FlatMap4 {

	public static void main(String[] args) {
		 List<Emp8> employees = Arrays.asList(

		            new Emp8("Ravi",
		                Arrays.asList("Java", "SQL")),

		            new Emp8("Rahul",
		                Arrays.asList("Python", "HTML")),

		            new Emp8("Arun",
		                Arrays.asList("Spring Boot", "React"))
		        );
		 List<String> result = employees.stream()
		            .flatMap(e -> e.skills.stream())
		            .collect(Collectors.toList());
		 System.out.println(result);
	}

}
