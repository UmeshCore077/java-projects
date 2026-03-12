package Taskjava;

public class Task21_compare {

	public static void main(String[] args) {
		int arr[]= {13,2,8,4,5,1};
		int x=arr[arr.length-1];
		System.out.println(x);
		for(int i=arr.length-2;i>0;i--) {
			if(arr[i]>x) {
				System.out.println(arr[i]);
				x=arr[i];
			}
	
	 
		}
	}

}
