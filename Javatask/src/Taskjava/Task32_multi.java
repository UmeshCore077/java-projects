package Taskjava;

public class Task32_multi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,3,4};	
		for(int i=0;i<arr.length;i++) {
			int pro=1;
			for(int j=0;j<arr.length;j++) {
				if(i!=j) {
					pro=pro*arr[j];	
				}
			}
			System.out.println(pro); 
		}
     }
	}

