/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int oldGuess =0, guess = 0, count = 0, number = (int) (Math.random() * 1000);
	
		while (guess != number) {
			guess = sc.nextInt();
			
			
			if (guess != oldGuess) {
				oldGuess = guess;
				count++;
			}
			
			
			if (guess == number) {
				System.out.println("Correct!!!");
				System.out.println("Guesses: " + count);
			} else if (guess > number) System.out.println("Lower");
			else (guess < number) System.out.println("Higher");
			}
		}
	}
}
