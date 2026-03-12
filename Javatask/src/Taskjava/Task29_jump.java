
package Taskjava;

public class Task29_jump {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,3,2,1,0,6};
		int i=0;
		int count=0;
			while(i<arr.length) {
			System.out.println(arr[i]);
			i=i+arr[i];	
			if(i>=arr.length) {
				System.out.println("exceed the length");
			}else if(arr[i]==0) {
				System.out.println("i am struck");
				break;
			}
			count++;
		}
		System.out.println(count);
}
}
