/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int oldGuess = 0;
		int guess = 0;
		int count = 0;
		int number = (int) (Math.random() * 1000);
	
		while (guess != number) {
			
			guess = sc.nextInt();
			
			
			if (guess != oldGuess) {
				oldGuess = guess;
				count++;
			}
			
			
			if (guess == number) {
				System.out.println("Correct!!!");
				System.out.println("Guesses: " + count);
			} else if (guess > number) {
				System.out.println("Lower");
			} else if (guess < number) {
				System.out.println("Higher");
			}
		}
	}
}
