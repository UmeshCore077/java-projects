package Practice;

import java.util.Scanner;

public class Maxminarr {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a size number: ");
		int size=sc.nextInt();
		int[] arr=new int[size];
		System.out.println("Enter "+ size +" number:");
		
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		int min=arr[0];
		
		for(int i=0;i<size;i++) {
			if(arr[i]>max) {
				max=arr[i];	
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		int secmax=min;
		int secmin=max;
		for(int i=0;i<size;i++) {
			if(arr[i]<max && arr[i]>secmax) {
				secmax=arr[i];	
			}
			if(arr[i]>min && arr[i]<secmin) {
				secmin=arr[i];
			}
		}
		System.out.println("First max:" +max);
		System.out.println("First min:" +min);
		System.out.println("Second max:" +secmax);
		System.out.println("Second min:" +secmin);
		

	}

}
