package Taskjava;

public class Task24_pattern {

	public static void main(String[] args) {
		int n=10;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if(i==j || j==n-i+1) {
					System.out.print(i+" ");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		System.out.println("**************************");
		int mid=n/2;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				if((i==j || j==n-i+1) && i<=mid+1) {
					System.out.print(i+" ");
				}
				else if((i==j || j==n-i+1) && i>mid+1) {
					System.out.print(n-i+1 +" ");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}
		System.out.println("**********************");

		        for (int i = 0; i < n; i++) {
		            int num = 1;
		            for(int j=n-1;j>i;j--) {
		            	System.out.print(" ");
		            }
		            for (int j = 0; j <= i; j++) {
		                System.out.print(num + " ");
		                num = num * (i - j) / (j + 1);
		            }
		            System.out.println();
		        }
		    }

	}

