package com.lamdaexp;

//Predicate -> Even numbers using predicate
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Predicate11 {

	public static void main(String[] args) {
		List<Integer> li = Arrays.asList(10, 23, 44, 55, 66, 75, 69);
		Predicate<Integer> p = n -> n % 2 == 0;
		for (Integer n : li) {
			if (p.test(n)) {
				System.out.print(n+" ");
			}
		}

	}

}
