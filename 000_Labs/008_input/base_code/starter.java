/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner scan = new Scanner(System.in);
		System.out.print("name:");
		String name = scan.nextLine();
		
		System.out.print("age:");
		int age = scan.nextInt();
		scan.nextLine();
		
		System.out.print("Birthday Month:");
		String bMonth = scan.nextLine();
		
		System.out.print("Birthday Day:");
		int bDay = scan.nextInt();
		scan.nextLine();
		
		System.out.print("Birthday Year:");
		int bYear = scan.nextInt();
		scan.nextLine();
		
		System.out.println("Your Name is " + name + ", your age is : " + age + ", your birthday is " + bMonth + " " + " " + bDay + " " + bYear);
		
		System.out.print("How much is a Buck Fifty? $");
		Double buckFifty = scan.nextDouble();
		if (Math.abs(buckFifty - 1.50) < 0.01) {
			System.out.print("correct");
		}else {
			System.out.print("incorrect");
		}
	}
}
