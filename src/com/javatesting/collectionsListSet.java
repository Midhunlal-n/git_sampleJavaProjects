package com.javatesting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;

public class collectionsListSet {

	public static void main(String[] args) {

		// ArrayList example
		// Duplicates allowed, maintains insertion order, allows random access
		ArrayList<String> list = new ArrayList<String>();
		list.add("Java");
		list.add("Python");
		list.add("Java");
		list.add("C++");

		System.out.println("List: " + list);
		System.out.println("Element at index 1: " + list.get(1));
		System.out.println("Size of list: " + list.size());
		list.remove(1);
		System.out.println("List after removal: " + list);
		System.out.println("--------------------------------------");

		// Set example
		// No duplicates allowed, does not maintain insertion order, no random access
		HashSet<String> set = new HashSet<String>();
		set.add("Java");
		set.add("Python");
		set.add("Java"); // Duplicate, will be ignored
		set.add("C++");

		System.out.println("\nSet: " + set);
		System.out.println("Size of set: " + set.size());
		set.remove("Python");
		System.out.println("Set after removal: " + set);

		// Iterating through set
		System.out.println("\nIterating through set:");
		Iterator<String> it = set.iterator();
		while (it.hasNext()) {
			System.out.println("Set element: " + it.next());
		}
		System.out.println("--------------------------------------");

		// HashMap example
		// Key-Value pairs, no duplicate keys, allows null values

		HashMap<String, String> map = new HashMap<String, String>();
		map.put("Name", "John");
		map.put("city", "London");
		map.put("job", "Engineer");
		map.put("city", "New York"); // Duplicate key, will update value
		map.put("country", null); // Null value allowed

		System.out.println("\nMap: " + map);
		System.out.println("Value for key 'city': " + map.get("city"));
		System.out.println("Size of map: " + map.size());
		System.out.println("--------------------------------------");

		// HashTable example
		// Key-Value pairs, no duplicate keys, does not allow null keys or values,
		// synchronized
		// Only one thread can access at a time

		Hashtable<String, String> table = new Hashtable<String, String>();
		table.put("Name", "Alice");
		table.put("city", "Paris");
		table.put("job", "Designer");

		System.out.println("\nTable: " + table);
		System.out.println("Value for key 'city': " + table.get("city"));

	}

}
