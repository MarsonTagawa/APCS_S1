/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Dog a = new Dog("bob");
		a.setAge(15);
		
		Dog b = new Dog("barry", "Golden Retriever");
		
		if(!a.isSleeping()) {
			a.bark();
			b.bark();
		} else System.out.println(a.getName() + " is sleeping");
	}
}
