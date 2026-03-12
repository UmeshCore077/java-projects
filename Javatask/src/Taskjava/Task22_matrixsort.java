package Taskjava;

public class Task22_matrixsort {

	public static void main(String[] args) {
		int a[]= {1,2,3};
		int b[]={4,5,6};
		int arr[]=new int[a.length+b.length];
		
		int index=0;
		for(int i=0;i<a.length;i++) {
			arr[index++]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			arr[index++]=b[i];
					
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}

}
