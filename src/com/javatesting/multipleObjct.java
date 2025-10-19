package com.javatesting;

public class multipleObjct {
	String name;
	String address;
	static String city = "New York";
	static int serialnumber = 0;

	public multipleObjct(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public void display() {
		serialnumber++;
		System.out.println(serialnumber + " - " + name + " - " + address + " - " + city);
	}

	public static void main(String[] args) {
		multipleObjct obj1 = new multipleObjct("John", "123 Street");
		multipleObjct obj2 = new multipleObjct("Alice", "456 Avenue");
		obj1.display();
		obj2.display();
	}

}
