package Taskjava;

import java.util.Scanner;

public class Task35_exception {

	public static void main(String[] args) {
		// TODO Auto-generated method 
        int arr[]= {1,2,3,4,5};
        	try {
        		Scanner sc=new Scanner(System.in);
        		System.out.println("Enter a pos:");
        		int pos=sc.nextInt();
        		int a=arr[pos];
        		System.out.println("Enter string format:");
        		String num=sc.next();
        		int b=Integer.parseInt(num);
        		System.out.println(b/a);
        		
        	}
           catch(Exception e) {
        	   System.err.println(e.getMessage());    
           }
           finally{
        	   System.out.println("Program executed");
           }
		
		

	}

}
