package com.innerclasses;
//static inner class
class StaticOuter1 {
	int a = 10;
	static int b = 20;

	static class StaticInner1 {
		void hello() {
			System.out.println("VALUE OF B :" + b);
		}
	}
}

public class Inner4 {

	public static void main(String[] args) {
		StaticOuter1.StaticInner1 inot = new StaticOuter1.StaticInner1();
		inot.hello();
	}

}
