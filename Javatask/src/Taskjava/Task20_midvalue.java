package Taskjava;

public class Task20_midvalue {

	public static void main(String[] args) {
		int n[]= {5,9,10,11,5,6,1};
		for(int i=0;i<n.length/2;i++) {
			for(int j=i+1;j<n.length/2;j++) {
				if(n[i]<n[j]) {
					int temp=n[i];
					n[i]=n[j];
					n[j]=temp;
					}
				if(n[i]>n[j]) {
					int temp=n[i];
					n[i]=n[j];
					n[j]=temp;
					
				}
			}
			System.out.println(n[i]);
		}
		for(int i=0;i<n.length/2+1;i++) {
			for(int j=i+1;j<n.length/2+1;j++) {
				if(n[i]>n[j]) {
					int temp=n[i];
					n[i]=n[j];
					n[j]=temp;
					}
				
		


			}}}}
