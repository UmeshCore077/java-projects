package com.javaintro;

public class Cricketer {
	int ino;
	String name;
	static int countryid;
	static String countryname;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("main method stsrted:");
		Cricketer msd=new Cricketer();
		countryid=91;
		countryname="India";
		msd.ino=7;
		msd.name="Mahendra singh Dhoni";
		System.out.println("Jersey no:" +msd.ino);
		System.out.println("Cricketer name: " +msd.name);
		System.out.println("country id:" +countryid);
		System.out.println("Country name:" +countryname);
		
		
		

		
	}

}
