package Taskjava;

public class Task16_sorting {

	public static void main(String[] args) {
		int arr[]= {11,46,22,8,55};
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i;j<arr.length;j++) {
				int a=arr[i]%10;
				int b=arr[j]%10;
				if(a>b) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					break;
					
				}
					
			}
			System.out.print(arr[i] +" ");
		}

	}

}
