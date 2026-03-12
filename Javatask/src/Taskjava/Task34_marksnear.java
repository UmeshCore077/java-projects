package Taskjava;

public class Task34_marksnear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {92,86,99,18,36,41};
		for(int i=0;i<arr.length;i++) {
			int r=arr[i]%10;
			if(arr[i]>5) {
				arr[i]=arr[i]-r;
			}
			if(arr[i]<5) {
				arr[i]=arr[i]+(10+r);
			}
		}
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i] +" ");
			
		}

	}

}
