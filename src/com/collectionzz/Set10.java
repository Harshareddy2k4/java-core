package com.collectionzz;

import java.util.HashSet;
import java.util.Set;

public class Set10 {

	public static void main(String[] args) {
		Set<Integer> s = new HashSet<>();

        s.add(100);
        s.add(200);
        s.add(300);
        s.forEach(x->System.out.println(x));

	}

}
