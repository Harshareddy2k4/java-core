package com.lamdaexp;

//Functional Interface -> With default and static methods
@FunctionalInterface
interface G {
	void show();

	default void hello() {
		System.out.println("KALYANI");
	}

	static void display() {
		System.out.println("Baagundu poooo!!!!!!!!");
	}
}

class Test1 implements G {

	@Override
	public void show() {
		System.out.println("HAA AAAH AHAHAHAHHHHHHHHHH");

	}

}

public class Predicate14 {

	public static void main(String[] args) {
		G obj = new Test1();
		obj.hello();
		obj.show();
		G.display();

	}

}
