/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static String randName() {
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey";
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
			default: return "Happy";
		}
	}

	public static void main(String args[]) {
		int dwarvesNumber = 7;
		int matches = 0;
		String name1 = randName();

		PooleDwarf[] dwarves = new PooleDwarf[dwarvesNumber];

		for(int i = 0; i < dwarvesNumber; i++){
			String x = randName();
			dwarves[i] = new PooleDwarf(x, (int)(Math.random()*100));

			if(dwarves[i].isSameName(name1)) {
				matches++;
			}
		}

		System.out.println(name1 + " matches = " + matches);
	}
}
