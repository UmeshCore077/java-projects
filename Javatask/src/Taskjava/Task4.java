package Taskjava;

import java.util.Scanner;

public class Task4 {
	static boolean Prime(int n) {
		boolean status=true;
		if (n==0 || n==1) {
			return false;
		}
		
		
		for(int i=2;i<n;i++) {
			if(n%i==0) {
			  status=false;
			 break;
			}  
		}
				return status;		
			}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter num:");
		int n=sc.nextInt();
		int count=0;
		int num=0;
		
		for(int i=0;i<=n;i++) {
			if(Prime(i)) {
				count++;
				
			}
			if(count==n) {
				num++;
			}
		}
		System.out.println("Prime:" +count);	
		}
		
	}


