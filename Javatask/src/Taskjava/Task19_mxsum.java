package Taskjava;

import java.util.Scanner;

public class Task19_mxsum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		int n[][]=new int[row][col];
		int maxsum=0;
		
		for(int i=0;i<row;i++) {
			int rsum=0;
			for(int j=0;j<col;j++) {
				rsum=rsum+n[i][j];
				}
		if(rsum>maxsum) {
			maxsum=rsum;
		}
		}
		System.out.println(maxsum);
	}
}
