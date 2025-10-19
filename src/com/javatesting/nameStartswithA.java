package com.javatesting;

import java.util.ArrayList;

public class nameStartswithA {

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Alice");
		names.add("Bob");
		names.add("Anna");
		names.add("Charlie");
		names.add("David");
		names.add("Amanda");
		int count = 0;

		// Print names starting with 'A'
		System.out.println("Names starting with 'A':");
		for (String name : names) {
			if (name.startsWith("A")) {
				System.out.println(name);
				count++;

			}
		}
		System.out.println("Total names starting with 'A': " + count);

	}

}
