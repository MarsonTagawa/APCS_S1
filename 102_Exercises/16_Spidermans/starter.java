/*
	Author: 
	Date: 
	Collaborator(s):
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Spiderman tobyMaguire = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman andrewGarfield = new Spiderman("Andrew Garfield", 40, "Electro");
		Spiderman tomHolland = new Spiderman("Tom Holland", 27, "The Vulture");
		Spiderman milesMorales = new Spiderman("milesMorales", 13, "King Pin");
		
		System.out.println(tomHolland.getAge());
		tomHolland.setAge(5);
		System.out.println(tomHolland.getAge());
	}
}
