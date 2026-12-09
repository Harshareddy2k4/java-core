package com.innerclasses;

//Non Static inner class
class NonOuter1 {
	int a = 10;

	class NonInner {
		void hello() {
			System.out.println("VALUE OF A :" + a);
		}
	}
}

public class Inner1 {

	public static void main(String[] args) {
		NonOuter1 out = new NonOuter1();
		NonOuter1.NonInner in1 = out.new NonInner();
		in1.hello();
	}

}
