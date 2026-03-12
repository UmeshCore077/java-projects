package Taskjava;

public class Task10 {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6,7,8,9};
		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				System.out.println("Even Index:");
				System.out.println("Index " +i+" -->" +arr[i]);
			}
		}
		for(int i=0;i<arr.length;i++) {
			if(i%2!=0) {
				System.out.println("odd Index:");
				System.out.println("Index" +i+"-->" +arr[i]);
			}
		}
			
		}

	

}
