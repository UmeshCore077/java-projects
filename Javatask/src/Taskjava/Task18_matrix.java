package Taskjava;

import java.util.Scanner;

public class Task18_matrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		int col=sc.nextInt();
		int n[][]=new int[rows][col];
		for(int i=0;i<rows;i++) {
			for(int j=0;j<col;j++) {
				n[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<rows;i++) {
			for(int j=0;j<col;j++) {
			
				if(n[i][j]==0){
					for(int k=0;k<col;k++) {
						if(n[j][k]!=0) {
							n[j][k]=2;
							
						}
					}
					for(int k=0;k<rows;k++) {
						if(n[i][k]!=0){
							n[i][k]=2;
							
						}
				
					}
				}
				
			}
		}
		for(int i=0;i<rows;i++) {
			for(int j=0;j<col;j++) {
				if(n[i][j]==1) {
					System.out.print(n[i][j] +" ");
				}
				else {
					n[i][j]=0;
					System.out.print(n[i][j] +" ");
				}
			}
			System.out.println();
		}
		
		
		
		

	}

}

