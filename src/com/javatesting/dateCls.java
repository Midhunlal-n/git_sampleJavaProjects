package com.javatesting;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class dateCls {

	public static void main(String[] args) {
		Date dobj = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		System.out.println("Current date: " + sdf.format(dobj));
		System.out.println("Current date and time (Without simpledateformat): " + dobj.toString());
		
		
		System.out.println("------------------------------------");
		Calendar cal = Calendar.getInstance();
		System.out.println("Using Calendar class - "+cal.get(Calendar.DAY_OF_MONTH));
		
	}

}
