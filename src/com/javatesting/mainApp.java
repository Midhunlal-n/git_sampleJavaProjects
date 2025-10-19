package com.javatesting;

public class mainApp {

	public static void main(String[] args) {
		helper helpobj = new helper();
		String message = helpobj.getWelcomeMessage("Midhunlal");
		System.out.println(message);

	}

}
