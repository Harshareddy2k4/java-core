package com.lamdaexp;

//Functional Interface -> Bulit-in 1
import java.util.function.Predicate;

public class Predicate15 {

	public static void main(String[] args) {
		Predicate<Integer> p = new Predicate<Integer>() {

			@Override
			public boolean test(Integer t) {

				return t > 10;
			}

		};
		System.out.println(p.test(69));
		System.out.println(p.test(2));

	}

}
