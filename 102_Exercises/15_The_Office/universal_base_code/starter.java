/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		Employee Dwight_Schrute = new Employee(1987,"Dwight", "Schrute",4416.66);
		Employee Jim_Halpert = new Employee(2474,"Jim", "Halpert",4416.66);
		Employee Pam_Beesly = new Employee(2011, "Pam", "Beesly",2250);
		
		michael.raiseSalary(50);
		Dwight_Schrute.raiseSalary(50);
		Jim_Halpert.raiseSalary(50);
		Pam_Beesly.raiseSalary(50);
		
		michael.employeeToString();
		Dwight_Schrute.employeeToString();
		Jim_Halpert.employeeToString();
		Pam_Beesly.employeeToString();
	}
}
