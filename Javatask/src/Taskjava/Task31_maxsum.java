package Taskjava;

public class Task31_maxsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {-1,-3,-4,-1,2,-1,6,2,-5,4};
		int maxsum=0;
		int start=0;
		int end=0;
		for(int i=0;i<arr.length;i++) {
			int sum=0;
			for(int j=i ;j<arr.length;j++) {
				sum=sum+arr[j];
				if(sum>maxsum) {
					maxsum=sum;
					start=i;
					end=j;
					
					}
				}
			}
		System.out.println("maxsum: " +maxsum);
		for(int i=start;i<=end;i++) {
			System.out.print(arr[i] +" ");
		}
		}

	}

