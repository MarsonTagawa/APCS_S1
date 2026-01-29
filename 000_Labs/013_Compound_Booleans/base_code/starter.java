/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int largest = 0;
		int smallest = 0;
		
		

		System.out.println("Input 3 Numbers and I will find the largest and the smallest!");
		
		System.out.print("Num 1:"); 
		int num1 = sc.nextInt();
		
		System.out.print("Num 2:");
		int num2 = sc.nextInt();
		
		System.out.print("Num 3:");
		int num3 = sc.nextInt();
		
		
		if ((num1 > num2) && (num1 > num3)) {largest = num1;};
		if ((num2 > num1) && (num2 > num3)) {largest = num2;};
		if ((num3 > num1) && (num3 > num2)) {largest = num3;};
		
		if ((num1 < num2) && (num1 < num3)) {smallest = num1;};
		if ((num2 < num1) && (num2 < num3)) {smallest = num2;};
		if ((num3 < num1) && (num3 < num2)) {smallest = num3;};
	
		System.out.println("Largest = " + largest); 
		System.out.println("Smallest = " + smallest); 
	}
}
