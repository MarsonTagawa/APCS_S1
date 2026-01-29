/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		if (num1 % 2 == 0) {System.out.println("num1: even");} else System.out.println("num1: odd");
		if (num2 % 2 == 0) {System.out.println("num2: even");} else System.out.println("num2: odd");
		if ((num1 % 3 == 0) && (num1 / 4 == 0) && (num1 / 5 ==0)) {System.out.println("num1: yes");} else System.out.println("num1: no");
		if ((num2 % 3 == 0) && (num2 / 4 == 0) && (num2 / 5 ==0)) {System.out.println("num2: yes");} else System.out.println("num2: no");
	}
}
