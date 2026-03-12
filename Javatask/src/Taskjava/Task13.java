package Taskjava;

import java.util.Scanner;

public class Task13 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size: ");
		int size=sc.nextInt();
		int num[]=new int[size];
		System.out.println("Enter "+size+" value:");
		
		for(int i=0;i<size;i++) {
			num[i]=sc.nextInt();
		}
		int count=1;
		for(int i=0;i<num.length;i++) {
			
			for(int j=i+1;j<num[i];j++) {
				if(num[i]==num[j]) {
					count++;	
				}
			}
			if(count>1) {
			System.out.println("Dupliate" +num[i] +"-->" +count);	
		}
		

	}

}}
