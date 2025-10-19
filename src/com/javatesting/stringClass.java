package com.javatesting;

public class stringClass {

	public static void main(String[] args) {
		String str = "Hello World";
		System.out.println("Original String: " + str);
		System.out.println("Length of the string: " + str.length());
		System.out.println("Character at index 4: " + str.charAt(4));
		System.out.println("Substring from index 0 to 5: " + str.substring(0, 5));
		System.out.println("Substring from 6: " + str.substring(6));
		System.out.println("Index of 'World': " + str.indexOf("W"));
		// Split the string based on space
		String[] words = str.split(" ");
		System.out.println("Splitted words:" + words[0] + " and " + words[1]);

		// String Reverse
		System.out.println("\n--------------");
		String original = "abcdef";
		String reversed = "";
		for (int i = original.length() - 1; i >= 0; i--) {
			reversed = reversed + original.charAt(i);
		}
		System.out.println("Original String: " + original);
		System.out.println("Reversed String: " + reversed);
		if (original.equals(reversed)) {
			System.out.println("The string is a palindrome.");
		} else {
			System.out.println("The string is not a palindrome.");
		}
	}

}
