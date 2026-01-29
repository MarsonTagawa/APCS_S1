/*
 *	Author:
 *  Date:
*/

import java.util.Scanner;

class starter {
	public static boolean checkPrime(int num) {
		if (num<2) return false;
		for (int i=2; i <= num-1; i++) {
			if (num%i == 0) return false;
		}
		return true;
	}

	public static void printPrimes(int num) {
		while (num>1) {
			if (checkPrime(num)) System.out.println(num);
			num--;
		}
	}

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int a = sc.nextInt();
		printPrimes(a);
	}
}
