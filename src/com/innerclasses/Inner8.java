package com.innerclasses;
class LocalOuter1 {
	static int a = 10;

	LocalOuter1(){
		class LoaclInner {
			void hello() {
				System.out.println("LOCAL METHOD CALLED ");
				System.out.println("VALUE OF A :" + a);
			}
		}
		LoaclInner l = new LoaclInner();
		l.hello();

	}
}

public class Inner8 {

	public static void main(String[] args) {
		
		LocalOuter1 lo = new LocalOuter1();

	}

}
