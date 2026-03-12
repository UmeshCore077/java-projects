package Taskjava;

import java.util.Arrays;

public class Task33_addon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {12,132,3,34,57};
		String arr1[]=new String[arr.length];
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			int n=arr[i];
			while(n!=0) {
				int res=n%10;
				sum=sum+res;
				n=n/10;
				
			}
			String res=String.valueOf(sum);
			arr1[i]=arr[i]+res;
			
			}
		System.out.print(Arrays.toString(arr));
		for(String x:arr1) {
			System.out.print(x+" ");
			
		}
}
}
