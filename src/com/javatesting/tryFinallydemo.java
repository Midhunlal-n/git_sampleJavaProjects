package com.javatesting;

public class tryFinallydemo {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;

		try {
			int c = a / b;
			System.out.println("Result: " + c);
		} catch (ArithmeticException e) {
			System.out.println("Exception caught: Division by zero is not allowed.");
		} catch (Exception e) {
			System.out.println("An unexpected error occurred");
		}

		finally {
			System.out.println("This block is always executed.");
		}

	}

}
