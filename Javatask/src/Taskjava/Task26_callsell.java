package 
Taskjava;

public class Task26_callsell {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []n= {10,1,9,6,13,27,46};
		int max=0;
		int buyday=0;
		int sellday=0;
		int profit=0;
		for(int i=0;i<n.length;i++) {
			for(int j=i+1;j<n.length;j++) {
				if(n[j]>n[i]) {
					profit=n[j]-n[i];
				}
				else {
					profit=n[i]-n[j];
				}
				if(profit>max) {
					max=profit;
					buyday=i;
					sellday=j;	

				}
				
			}
			
		}
		System.out.println(max+" ");
		System.out.println(sellday+" ");
		System.out.println(buyday+" ");

	}

}
