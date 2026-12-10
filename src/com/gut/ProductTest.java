package com.gut;

public class ProductTest {

	public static void main(String[] args) {

		// for required data
		Product p1 = new Product.Productbuilder("HP VICTUS", 100000).build();
		System.out.println(p1);
		// for optional data
		Product p2 = new Product.Productbuilder("VIVO T3 PRO", 25000)
				.setCategory("MOBILE")
				.setDescription("ITS A GREAT MOBILE")
				.setDiscount(5000)
				.setStock(true)
				.setFreeshipping(true).build();
		System.out.println(p2);
		// To manipulate the data
		p2.setDiscount(1000);
		System.out.println(p2);
		p1.setName("AC");
		System.out.println(p1);

	}

}
