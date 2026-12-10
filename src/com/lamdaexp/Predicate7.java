package com.lamdaexp;

//Predicate -> condition check
import java.util.function.Predicate;

public class Predicate7 {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n % 2 == 0;
		System.out.println(p.test(4));
		System.out.println(p.test(69));

	}

}
