/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter number:");
		double num = sc.nextInt();
		
		System.out.println("next 5 ints:");
		for(int i=1;i<6;i++) {
			System.out.print((int) num + i + ", ");
		}
		System.out.println();
		
		System.out.println("next 5 multiples of " + num + ":");
		for(int i=0;i<5;i++) {
			System.out.print((int) num * (int) num + ", ");
		}
		System.out.println();
		
		System.out.println((int) num + " / 100:");
		System.out.println(num / 100);
		
		System.out.println((int)num + " / 10:");
		System.out.println(num / 10);
	}
}
