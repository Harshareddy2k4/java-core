package com.streamapis;
//Distinct with object type
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

class Emp2 {
	int id;
	String name;

	Emp2(int id, String name) {
		this.id = id;
		this.name = name;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Emp2))
			return false;

		Emp2 e = (Emp2) obj;
		return id == e.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}
	

public class Distinct4 {

	public static void main(String[] args) {
		 List<Emp2> emp = Arrays.asList(
				 	new Emp2(101, "Ram"),
		            new Emp2(102, "Ravi"),
		            new Emp2(101, "Ram")
		);
		 emp.stream()
         .distinct()
         .forEach(e -> System.out.println(e.id + " " + e.name)
         );;

	}

}
