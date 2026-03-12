package Taskjava;

import java.util.Scanner;

public class Task5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a num:");
		int a=sc.nextInt();
		System.out.println("enter a num:");
		int b=sc.nextInt();
		System.out.println("enter a num:");
		int n=sc.nextInt();
		int r=0;
		for(int i=0;i<=n;i++) {
			r=a+b;
			System.out.println("Fibonnaic:" +r);
			a=b;
			b=r;

		}
		
		
	}

}
