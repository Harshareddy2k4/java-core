package com.collectionzz;

import java.util.TreeSet;

public class Set7 {

	public static void main(String[] args) {
		TreeSet<String> ts = new TreeSet<>();

		ts.add("Python");
		ts.add("Java");
		ts.add("C");
		ts.add("Java");
		System.out.println(ts);
		System.out.println(ts.first());
		System.out.println(ts.last());
		System.out.println(ts.contains("C"));

	}

}
