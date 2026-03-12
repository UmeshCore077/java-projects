package Taskjava;

import java.util.Scanner;

public class Task6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a num");
		int n=sc.nextInt();
		int rev=0;
		while(n!=0) {
			if(n%10!=0) {
				rev=rev*10+n%10;
			}
			n=n/10;
		}
		System.out.println(rev);
		int x=0;
		while(rev!=0) {
			x=x*10+rev%10;
			rev=rev/10;
			
		}
		System.out.println(x);
	

	}

}
