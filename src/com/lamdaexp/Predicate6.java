package com.lamdaexp;

//Predicate -> using anonymous class
import java.util.function.Predicate;

public class Predicate6 {

	public static void main(String[] args) {
		Predicate<Integer> p = new Predicate<Integer>() {

			@Override
			public boolean test(Integer t) {
				return t > 10;
			}
		};
		System.out.println(p.test(10));
		System.out.println(p.test(69));
		System.out.println(p.test(4));

	}

}
