package com.javatesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class readfromProperties {

	public static void main(String[] args) throws IOException {
		Properties p = new Properties();
		FileInputStream fi = new FileInputStream(
				"C:\\Users\\midhunn\\eclipse-workspace\\sampleJava\\src\\com\\properties\\object.properties");
		p.load(fi);
		System.out.println(p.getProperty("name"));
	}

}
