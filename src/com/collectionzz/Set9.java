package com.collectionzz;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Set9 {

	public static void main(String[] args) {
		Set<String> s = new HashSet<>();

		s.add("Java");
		s.add("Python");
		s.add("SQL");
		Iterator<String> itr = s.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
