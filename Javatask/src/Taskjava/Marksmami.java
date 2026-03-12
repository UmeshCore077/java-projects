package Taskjava;

import java.util.Scanner;

public class Marksmami {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter th size:");
		int size=sc.nextInt();
		System.out.println("Enter the marks:");
		int arr[]=new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			}
		int high=arr[0];
		int low=arr[0];
		int sum=0;
		double avg=0;
		for(int i=1;i<size;i++) {
			if(high<arr[i]) {
				high=arr[i];	
			}
			
			if(low>arr[i]) {
				low=arr[i];
			}
			sum=sum+arr[i];
		    avg=sum/size;
		
		}
		System.out.println("High marks:" +high);
		System.out.println("low marks:" +low);
		System.out.println("Sum:" +sum);
		System.out.println("Avg:" +avg);
	

	}

}
