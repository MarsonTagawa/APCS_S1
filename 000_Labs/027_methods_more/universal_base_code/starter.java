/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		BankAccount account = null;

		System.out.println("Welcome to the ATM");

		while (true) {
			System.out.println("\nPlease choose an option:");
			System.out.println("1 - Create an Account");
			System.out.println("2 - Check Balance");
			System.out.println("3 - Display Account Info");
			System.out.println("4 - Exit");

			int select = sc.nextInt();
			sc.nextLine();

			if (select == 1) {
				System.out.println("Create an account:");
				System.out.println("1 - No info");
				System.out.println("2 - Name only");
				System.out.println("3 - Name and initial deposit");

				int choice = sc.nextInt();
				sc.nextLine();

				if (choice == 1) {
					account = new BankAccount();
					System.out.println("Account created with default info");
				}
				else if (choice == 2) {
					System.out.print("Enter name: ");
					String name = sc.nextLine();
					account = new BankAccount(name);
					System.out.println("Account created for " + name);
				}
				else if (choice == 3) {
					System.out.print("Enter name: ");
					String name = sc.nextLine();
					System.out.print("Enter initial deposit: ");
					double deposit = sc.nextDouble();
					sc.nextLine();
					account = new BankAccount(name, deposit);
					System.out.println("Account created for " + name + " with $" + deposit);
				}
				else {
					System.out.println("Invalid option.");
				}
			}

			else if (select == 2) {
				if (account == null) {
					System.out.println("No account found. Please create one first.");
				} else {
					account.checkBalance();
				}
			}

			else if (select == 3) {
				if (account == null) {
					System.out.println("No account found. Please create one first.");
				} else {
					account.displayAccountInfo();
				}
			}

			else if (select == 4) {
				System.out.println("Thank you for using the ATM");
				break;
			}

			else {
				System.out.println("Invalid selection. Try again.");
			}
		}
	}
}
