package com.lamdaexp;

//LAMDA EXP - Without parameters
@FunctionalInterface
interface A {
	void display();
}

public class Predicate1 {

	public static void main(String[] args) {
		A obj = () -> {
			System.out.println("I AM HARSHA REDDY");
		};
		obj.display();
	}

}
