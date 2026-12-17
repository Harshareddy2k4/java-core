package com.streamapis;
//Stream API's ->map() example

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map4 {

	public static void main(String[] args) {
		List<Integer> salary = Arrays.asList(100000,200000,300000,350000,450000);
		List<Integer> updsalary =salary.stream().map(n->n+(n*10/100))
		.collect(Collectors.toList());
		System.out.println("old salarys :"+salary);
		System.out.println("Updated salary :"+updsalary);
		
	}

}
