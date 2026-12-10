package com.lamdaexp;

//Predicate basics
import java.util.function.Predicate;

public class Predicate5 {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n > 10;
		System.out.println(p.test(10));
		System.out.println(p.test(5));
		System.out.println(p.test(69));
	}

}
