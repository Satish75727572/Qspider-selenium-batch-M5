package com.DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class RradDataFromPropertiesFile {

	public static void main(String[] args) throws IOException 
	{
		//Create Object Of File class Present in java.io package
		File f = new File("C:\\Users\\Hp\\OneDrive\\Desktop\\ReadData.properties"); 
		
		//Create Object Of FileInputStream class Present in java.io package
		FileInputStream fio = new FileInputStream(f);
		
		//Create Object Of Properties class Present in java.io package
		Properties prop = new Properties();
		
		//Loading the data in the properties file in Key value format
		prop.load(fio);
		
		//Reading the data from the Property file using Key property ()
		String fs = prop.getProperty("FirstName");
		String ls = prop.getProperty("LastName");
		String email = prop.getProperty("EmailId");
		String cont = prop.getProperty("ContactNo");
		
		//Printing data from the properties file on Console
		System.out.println("First Name = "+fs);
		System.out.println("Last Name = "+ls);
		System.out.println("Email = "+email);
		System.out.println("Contact Naumber = "+cont);
	}

}
