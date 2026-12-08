package com.collectionss;

import java.util.ArrayList;
import java.util.Collection;
public class CollectionIntro {

	public static void main(String[] args) {
	Collection<String> girls = new ArrayList<>();
	
	girls.add("SAHITHI");
	girls.add("VARSHITHA");
	girls.add("VYSHNAVI");
	girls.add("SIRISHA");
	girls.add("KOWSAR");
	girls.add("DIVYA SRI");
	girls.add("MADHU");
	girls.add("MADHURI");
	girls.add("SRAVANI");
	girls.add("RAHEELA");
	System.out.println("girls list:"+girls);
	Collection<String>boys = new ArrayList<>();
	boys.add("RANGANATH");
	boys.add("BHARGAV");
	boys.add("LAKSHMAN");
	boys.add("NAVEEN");
	boys.add("RAMESH");
	boys.add("SHIVA");
	boys.add("AAKASH");
	boys.add("SAI");
	System.out.println("Boys list:"+boys);
	
	Collection<String>friends = new ArrayList<>();
	friends.addAll(boys);
	friends.addAll(girls);
	System.out.println("friends list:"+friends);
	
	}

}
