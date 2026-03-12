package Taskjava;

import java.util.Scanner;

public class Task7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a size number:");
		int size=sc.nextInt();
		int[]arr=new int[size];
		int count=0;
		System.out.println("Enter "+size + " number:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			
		
		}
		for(int i=0;i<arr.length;i++) {
		if(arr[i]%2==0) {
			System.out.println("Even number: "+arr[i]);
			count++;
		}
		else {
			System.out.println("Odd numbers:" +arr[i]);
			
		}
		System.out.println("Even count: " +count);
		}
			
		
	
		
		

	}

}
