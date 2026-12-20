package com.collectionzz;

import java.util.HashSet;

public class Set3 {

	public static void main(String[] args) {
		HashSet<String> hs = new HashSet<>();

        hs.add("Java");
        hs.add("Python");
        hs.add("SQL");
        hs.add("Java");
        System.out.println(hs);
        System.out.println(hs.contains("Java"));
        hs.remove("SQL");
        System.out.println(hs);
        System.out.println(hs.size());

	}

}
