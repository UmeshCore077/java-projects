package Taskjava;

public class Task15 {

	public static void main(String[] args) {
		int n[]= {1,2,2,3,4,4,5};
		for(int i=0;i<n.length-1;i++) {
			if(n[i]!=n[i+1]) {
				System.out.print(n[i]+" ");
				
			}
		}
			System.out.print(n[n.length-1]);
			} 
			
	}


