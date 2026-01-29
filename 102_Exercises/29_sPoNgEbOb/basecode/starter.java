/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		String word = sc.nextLine();
		String newWord = "";
		int count = 0;
		for (int i = 0; i < word.length(); i++) {
			String ch = word.substring(i, i + 1);

			if (ch.equals(" ")) {
				newWord += " ";
				count = 0;
			} else {
				if (count % 2 == 0)
					newWord += ch.toLowerCase();
				else
					newWord += ch.toUpperCase();
				count++;
			}
		}
		System.out.println(newWord);
	}
}

