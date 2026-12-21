package com.collectionzz;

import java.util.HashSet;
import java.util.Set;

public class Set8 {

	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();

		s.add(10);
		s.add(20);
		s.add(30);
		for (Integer x : s) {
			System.out.println(x);
		}

	}

}
