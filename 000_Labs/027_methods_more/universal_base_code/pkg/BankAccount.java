/* 
 * Author:  
 * Date: 
 */

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	public String owner;
	public int accountNumber;
	public double balance;
	public boolean isActive;
	public static Set<Integer> set = new HashSet<>();

	// -------CONSTRUCTORS-------
	public BankAccount() {
		owner = "unknown";
		accountNumber = getAccountNumber();
		balance = 0.00;
		isActive = true;
	}

	public BankAccount(String i) {
		owner = i;
		accountNumber = getAccountNumber();
		balance = 0.00;
		isActive = true;
	}

	public BankAccount(String i, double j) {
		owner = i;
		accountNumber = getAccountNumber();
		balance = j;
		isActive = true;
	}

	// -------METHODS-------
	public static int getAccountNumber() {
		int i = (int) (Math.random() * (100 - 50 + 1) + 50);

		while (set.contains(i)) {
			i = (int) (Math.random() * (100 - 50 + 1) + 50);
		}

		set.add(i);
		return i;
	}

	public void checkBalance() {
		System.out.println("Current balance: $" + balance);
	}

	public void displayAccountInfo() {
		System.out.println("----- Account Information -----");
		System.out.println("Owner: " + owner);
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Balance: $" + balance);
		System.out.println("Active: " + isActive);
		System.out.println("--------------------------------");
	}
}
