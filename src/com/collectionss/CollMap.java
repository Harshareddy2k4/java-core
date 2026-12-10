package com.collectionss;

//map and hash maps in java
import java.util.HashMap;
import java.util.Map;

public class CollMap {

	public static void main(String[] args) {
		Map<String, Integer> rom = new HashMap<>();
		rom.put("HARSHA", 0);
		rom.put("sunitha", 1);
		rom.put("sahitha", 2);
		rom.put("siri", 3);
		rom.put("vyshu", 4);
		rom.put("praneetha", 5);
		rom.put("praneela", 6);
		System.out.println(rom);
		System.out.println(rom.get("praneetha"));
		System.out.println(rom.remove("sunitha"));
		System.out.println(rom);
		System.out.println(rom.containsValue(4));
		System.out.println(rom.containsKey("vyshu"));

	}

}
