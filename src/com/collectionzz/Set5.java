package com.collectionzz;

import java.util.LinkedHashSet;

public class Set5 {

	public static void main(String[] args) {
		LinkedHashSet<String> lhs = new LinkedHashSet<>();

		lhs.add("Apple");
		lhs.add("Banana");
		lhs.add("Mango");
		lhs.add("Orange");
		lhs.remove("Banana");
		System.out.println(lhs);
		System.out.println(lhs.contains("Banana"));

	}

}
