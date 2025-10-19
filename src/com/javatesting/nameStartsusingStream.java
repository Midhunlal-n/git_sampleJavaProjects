package com.javatesting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class nameStartsusingStream {

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Alice");
		names.add("Bob");
		names.add("Anna");
		names.add("Charlie");
		names.add("David");
		names.add("Amanda");

		// Print names starting with 'A' using Stream API
		System.out.println("Names starting with 'A':");
		names.stream().filter(name -> name.startsWith("A")).forEach(System.out::println);
		int count = (int) names.stream().filter(name -> name.startsWith("A")).count();
		System.out.println("Total names starting with 'A': " + count);

		System.out.println("--------------------------------------");
		System.out.println("Names having length greater than 4:");
		names.stream().filter(name -> name.length() > 4).forEach(System.out::println);
		int countLength = (int) names.stream().filter(name -> name.length() > 4).count();
		System.out.println("Total names having length greater than 4: " + countLength);

		System.out.println("--------------------------------------");
		String arrnames[] = { "Alice", "Bob", "Anna", "Charlie", "David", "Amanda" };
		System.out.println("Names starting with 'A' from array:");
		List<String> nameList = Arrays.asList(arrnames);
		nameList.stream().filter(name -> name.startsWith("A")).forEach(System.out::println);
		System.out.println("--------------------------------------");
		System.out.println("Names ending with 'a' in uppercase:");
		nameList.stream().filter(name -> name.endsWith("a")).sorted().map(String::toUpperCase).forEach(System.out::println);
		boolean match = nameList.stream().anyMatch(name -> name.equalsIgnoreCase("ALICE"));
		System.out.println("Is there any name matching 'ALIiCE'? " + match);
		
		List <String> newList = nameList.stream().filter(name -> name.length() > 4).toList();
		System.out.println("New List with names having length greater than 4: " + newList);
	}

}
