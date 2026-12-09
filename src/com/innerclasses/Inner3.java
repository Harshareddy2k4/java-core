package com.innerclasses;

//Non static 3 with constructor
class NonOuter3 {

	class NonInner3 {
		int a;

		NonInner3(int a) {
			this.a = a;
		}

		void display() {
			System.out.println("VALUE OF A :" + a);
		}
	}

}

public class Inner3 {

	public static void main(String[] args) {

		NonOuter3 out = new NonOuter3();
		NonOuter3.NonInner3 in1 = out.new NonInner3(10);
		in1.display();

	}

}
