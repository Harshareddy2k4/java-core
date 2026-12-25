package com.collectionzz;

import java.util.HashMap;

public class Map2 {

	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<>();

		map.put(101, "Harsha");
		map.put(102, "Rahul");
		map.put(103, "Kumar");
		map.put(104, "Harsha");
		map.put(103, "Kumar");
		map.put(null, " ");

		System.out.println(map);

	}

}
