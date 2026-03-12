package Taskjava;

import java.util.Scanner;

public class Task3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a num:");
		int n=sc.nextInt();
		int sum=0;
		for(int i=0;i<=n/2;i++) {
			sum+=i;
			
			
		} 
		System.out.println("Perfect Number:" +sum);
	}
	}



