package Taskjava;

import java.util.Scanner;



public class Task28_chocolate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int choco_price=5;
		int raffle_per_choco=3;
		System.out.println("Enter number of chocolates:");
		int quantity=sc.nextInt();
		int count=1;
		int total_cost=0;
		int total_raffle=0;
		while(count<=quantity) {
			total_cost=total_cost+choco_price;
		    total_raffle=total_raffle+raffle_per_choco;
			count++;
		}
		System.out.println("Enter the total cost:" +total_cost);
		System.out.println("Enter the raffles: " +total_raffle);
		int used=sc.nextInt();
		int remaining=total_raffle-used;
		if(remaining>=0) {
			System.out.println("Enter the remaining" +remaining);
		}else {
			System.out.println("not enough raffes");
		}
		sc.close();
		
		

	}

}
