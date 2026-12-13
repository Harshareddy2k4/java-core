package com.lamdaexp;

//Built-in 4 -> Printing names using forEach()
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Predicate26 {

	public static void main(String[] args) {
		List<String> li = Arrays.asList("SAHITHI", "Vyshu", "Varshitha", "siri", "Kowshik");
		Consumer<String> c = names -> System.out.println(names);
		li.forEach(c);
	}

}
