package com.lamdaexp;

//Functional Interface basic
@FunctionalInterface
interface E {
	void show();
}

class Test implements E {

	@Override
	public void show() {
		System.out.println("I AM SINGLE AND YOUGUUUUU!!!!!");

	}

}

public class Predicate12 {

	public static void main(String[] args) {
		Test t = new Test();
		t.show();

	}

}
