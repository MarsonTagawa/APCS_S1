/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		boolean valid = false;
		int x = 0;
		int y = 0;

		while (!valid) {
			System.out.println("x must be less than y");
			System.out.print("x: ");
			x = sc.nextInt();
			System.out.print("y: ");
			y = sc.nextInt();

			if (x < y) {
				valid = true;
			} else {
				System.out.println("Invalid input. Try again.\n");
			}
		}

		int rand = (int)(Math.random() * (y - x + 1)) + x;
		System.out.println("Random number between " + x + " and " + y + ": " + rand);
	}
}
