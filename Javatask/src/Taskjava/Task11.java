package Taskjava;

public class Task11 {

	public static void main(String[] args) {
		int arr[]= {123,9123,234,2,3};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			int temp=arr[i];
			while(temp!=0) {
				temp=arr[i]%10;
				arr[i]/=10;
				if(temp==2) {
					count++;
					
				}	
			}
		}
		System.out.println("the count of 2 is:" +count);
		
		}

	}


