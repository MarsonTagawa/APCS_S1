/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String[] answers = {"Apple", "Dog", "Firetruck"};

        String[][] hints = {
            {"I am a fruit.", "I keep the doctors away."},      // Apple
            {"I am an animal.", "I am man's best friend."},    // Dog
            {"I am a vehicle.", "I put out fires"},         // Firetruck
        };

        int index = (int) (Math.random() * answers.length);
        String chosenAnswer = answers[index];
        String[] chosenHints = hints[index];

        System.out.println("Welcome to the Guessing Game!");
        System.out.println("You will get two hints. Try to guess the word!");

        System.out.println("Hint 1: " + chosenHints[0]);

        System.out.print("Your guess: ");
        String guess = sc.nextLine();

        if (guess.equalsIgnoreCase(chosenAnswer)) {
            System.out.println("Correct! The answer was: " + chosenAnswer);
        } else {
            System.out.println("Sorry, wrong answer.\nHint 2: " + chosenHints[1]);
            guess = sc.nextLine();
            if (guess.equalsIgnoreCase(chosenAnswer)) {
            System.out.println("Correct! The answer was: " + chosenAnswer);
            } else {
                System.out.println("Sorry, wrong answer. The correct answer was: " + chosenAnswer);
            }
        }
    }
}
