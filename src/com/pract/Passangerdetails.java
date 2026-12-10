package com.pract;

import java.util.Scanner;

public class Passangerdetails {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("ID :");
			String id = sc.next();
			int ids = Integer.parseInt(id);
			System.out.println("ENTER THE NAME :");
			String name = sc.next();
			int names = Integer.parseInt(name);
		} catch (NumberFormatException e) {
			e.getStackTrace();
		}
		System.out.println("ENTER NUMBER OF NAMES YOU WANT TO ENTER :");
		int a = sc.nextInt();
		String[] s = new String[a];
		for(int i =0;i<s.length;i++) {
			System.out.println("ENTER NAMES :");
			s[i] = sc.next();
		}
		System.out.println("NTER HOW MUCH DATA YOU WANT TO ENTER :");
		int b = sc.nextInt();
		Object[] t = new Object[b];
		for(int i =0;i<t.length;i++) {
			System.out.println("ENTER DATA :");
			t[i] = sc.next();
		}
		for(int i =0;i<t.length;i++) {
			System.out.println(t[i]);
		}
		sc.close();
	}
}
