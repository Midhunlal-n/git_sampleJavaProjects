package com.javatesting;

public class superChild extends superParent {
	String color = "Black";

	public void color() {
		String color = "Blue";
		System.out.println("Local color - " + color);
		System.out.println("Child color [This] - " + this.color);// This keyword is used to call the current class
																	// instance variable
		System.out.println("Parent color [Super] - " + super.color);
	}

	public static void main(String[] args) {
		superChild obj = new superChild();
		obj.color();

	}

}
