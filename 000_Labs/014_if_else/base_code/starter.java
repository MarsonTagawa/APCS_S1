/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int guess = 0;
		int number = (int) (Math.random() * 1000);
		
		while (guess != number) {
			
			guess = sc.nextInt();
			
			
			if (guess == number) {System.out.println("Correct");} else System.out.println("Incorrect");
		}
	}
}
