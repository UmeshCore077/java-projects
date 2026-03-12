package com.Exceptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileNotFoundException;



public class SqlException {

	public static void main(String[] args) throws FileNotFoundException,IOException,InterruptedException
	{
		// TODO Auto-generated method stub
	    File f=new File ("C:\\Exceptionhanding\\umesh.txt");
	    f.createNewFile();
	    FileReader fr=new FileReader(f);
	    int a=fr.read();
	    while(a!=-1) {
	    	System.out.print((char)a);
	    	Thread.sleep(150);
	    	a=fr.read();
	    	
	    }
	    
	    

	}

}
