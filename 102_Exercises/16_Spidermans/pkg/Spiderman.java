package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors actor?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?

	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	// Default constructor! 				Actor - Unknown, Age - 0, Villain - Unknown
	public Spiderman(){
		actor="unknown";
		age=0;
		villain="unknown";
	}

	// String Actor constructor! 			Age - 0, Villain Unknown 
	public Spiderman(String a) {
		age=0;
		villain="unknown";
		actor=a;
	}
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	public Spiderman(int a) {
		actor="unknown";
		villain="unknown";
		age=a;
	}
	// String Actor, int Age constructor! 	Villain Unknown
	public Spiderman(String a,int b) {
		age=b;
		actor=a;
		villain="unknown";
	}
	// String Actor, int Age, String Villain constructor!	
	public Spiderman(String a, int b, String c) {
		actor=a;
		age=b;
		villain=c;
	}
	
	// ---------------------------------------
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	public int getAge() {
		return this.age;
	}
	public int setAge(int a) {
		this.age=a;
		return this.age;
	}
	
	public String getactor() {
		return this.actor;
	}
	public String setactor(String a) {
		this.actor=a;
		return this.actor;
	}
	
	public String getvillain() {
		return this.villain;
	}
	public String setvillain(String a) {
		this.villain=a;
		return this.villain;
	}
	


	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
