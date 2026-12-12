package com.lamdaexp;

//Predicate -> Negate method
import java.util.function.Predicate;

public class Predicate10 {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n > 10;
		System.out.println(p.test(10));
		System.out.println(p.negate().test(10));

	}

}
