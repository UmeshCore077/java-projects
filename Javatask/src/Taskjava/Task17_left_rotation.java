package Taskjava;

public class Task17_left_rotation {

	public static void main(String[] args) {
		int n[]= {10,20,30,40,50};
		int temp=n[0];
		for(int i=0;i<n.length-1;i++) {
			n[i]=n[i+1];
			}
		 n[n.length-1]=temp
				 ;
		for(int x:n) {
			System.out.print(x+" ");		
		}
	}
}
