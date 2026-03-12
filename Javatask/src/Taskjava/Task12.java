package Taskjava;

public class Task12 {

	public static void main(String[] args) {
		int n[]= {212,4356,6767,7865};
		for(int i=0;i<n.length;i++) {
			String s="";
			int rev=0;
			int x=n[i];
			while(x>0) {
				x=x/10;
				s=rev+s;	
			}	
		}
		

	}

}
