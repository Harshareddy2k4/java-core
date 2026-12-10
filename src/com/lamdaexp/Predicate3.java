package com.lamdaexp;

//LAMDA EXP- using multiple parameters
@FunctionalInterface
interface C {
	void show(int a, int b);
}

public class Predicate3 {

	public static void main(String[] args) {
		C obj = (a, b) -> System.out.println("ADDITION OF TWO NUMBERS :" + (a + b));
		obj.show(100, 69);
	}

}
