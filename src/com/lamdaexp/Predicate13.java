package com.lamdaexp;

//Functional Interface ->with LAMDA EXP
@FunctionalInterface
interface F {
	void show();
}

public class Predicate13 {

	public static void main(String[] args) {
		F obj = () -> {
			System.out.println("HANGEOVRRRRRRRRRR!!!!");
		};
		obj.show();

	}

}
