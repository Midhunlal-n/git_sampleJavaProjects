package com.javatesting;

public class overridenChild extends overriddenParent {
	public void getData() {
		System.out.println("This is child class method");
	}

	public static void main(String[] args) {
		overridenChild obj = new overridenChild();
		obj.getData();// Child class method takes the preference

	}

}
