package com.innerclasses;
//Static inner class 2
class StaticOuter2 {
	int a = 10;
	static int b = 20;

	static class StaticInner2 {

		void hello(StaticOuter2 obj) {
			System.out.println(obj.a + b+" IS THE VALUE OF (A + B)");
		}

	}
}

public class Inner5 {

	public static void main(String[] args) {
		StaticOuter2 ot = new StaticOuter2();
		StaticOuter2.StaticInner2 inot1 = new StaticOuter2.StaticInner2();
		inot1.hello(ot);

	}

}
