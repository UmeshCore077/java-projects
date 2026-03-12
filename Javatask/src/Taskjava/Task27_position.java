package Taskjava;

public class Task27_position {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,12,133,15,2};
		
		for(int i=0;i<arr.length;i++) {
			int count=0;
			int t=arr[i];
			while(t!=0) {
	     		t=t/10;
				count++;
			}
			arr[i]=arr[i]*10+count;
			System.out.println(arr[i] + " ");
				
			
			}
		
		}

	}


