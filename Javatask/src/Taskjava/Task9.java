package Taskjava;

import java.util.Scanner;

public class Task9 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter values:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("search element:");
		int search=sc.nextInt();
		boolean isthere=true;
		for(int i=0;i<size;i++) {
			if(search==arr[i]) {
				System.out.println(i);
				isthere=false;
				break;
			}	
			}
		if(isthere) {
			System.out.println("element not exit");
		}
		}
		
	}


