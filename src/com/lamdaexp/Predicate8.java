package com.lamdaexp;

//Predicate -> using and operator
import java.util.function.Predicate;

public class Predicate8 {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n > 10;
		Predicate<Integer> p1 = n -> n < 50;
		Predicate<Integer> p3 = p.and(p1);
		System.out.println(p3.test(69));
		System.out.println(p3.test(44));
	}

}
