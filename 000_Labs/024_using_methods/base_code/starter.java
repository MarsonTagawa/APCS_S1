/*
 *	Author:  
 *  Date: 
*/

import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.*;

class starter {
   static long startTime = 0;
   static String[] sentences = new String[100];
   static int sentenceCount = 0;

   public static void main(String[] args) {
      System.out.println("Welcome to Type Quest!");
      System.out.println("It is currently " + getTime() + " and we're ready to play!");
      System.out.println("Given a sentence, type it as fast as possible!");
      System.out.println();

      Scanner sc = new Scanner(System.in);

      while (true) {
         System.out.println("------------------------------------------");
         System.out.println("Would you like to: ");
         System.out.println(" 1 - Play random");
         System.out.println(" 2 - Play set");
         System.out.println(" 3 - Quit");
         System.out.println();

         int gameMode = sc.nextInt();
         sc.nextLine();
         populateArrayList();
         String chosenSentence = "";

         if (gameMode == 3) {
            return;
         } else if (gameMode == 2) {
            System.out.println("Please enter what number sentence you'd like to play:");
            int sentenceNumber = sc.nextInt();
            sc.nextLine();
            chosenSentence = getSentence(sentenceNumber);
         } else if (gameMode == 1) {
            System.out.println("You've chosen to randomly select a sentence.");
            chosenSentence = getSentence();
         } else {
            System.out.println("You did not select correctly, please try again.");
            continue;
         }

         System.out.println();
         System.out.println("-----------------Your sentence is:-----------------");
         System.out.println(chosenSentence);
         System.out.println("---------------------------------------------------");
         System.out.println();

         countdown();
         startTimer();
         String typedSentence = sc.nextLine();
         double totalTime = endTimer();

         int errors = compareSentences(chosenSentence, typedSentence);
         System.out.println("Nice job! Here is your result!");
         System.out.println("Time: " + totalTime);
         System.out.println("Errors: " + errors + " / " + lettersInSentence(chosenSentence) + " letters");

         double lettersPerMinute = Math.round((lettersInSentence(chosenSentence) / totalTime * 60.0) * 100.0) / 100.0;
         System.out.println(lettersPerMinute + " letters per minute");

         double wordsPerMinute = Math.round((wordsInSentence(chosenSentence) / totalTime * 60.0) * 100.0) / 100.0;
         System.out.println(wordsPerMinute + " words per minute");
      }
   }

	// This method returns the local current time as a String
	public static String getTime(){
		LocalTime now = LocalTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("hh:mm:ss a");
        return now.format(format);
	}

	// This method starts a clock that can be used throughout the program
	public static void startTimer(){
		startTime = System.nanoTime();
	}

	// This method stops the timer clock and returns a double of the seconds and milliseconds of the stopwatch
	public static double endTimer(){
		long endTime = System.nanoTime();
		long timeSeconds = ((endTime - startTime)/1000000);
		double decSeconds = timeSeconds/1000.0;
		return decSeconds;
	}

	// This method does a 3 second countdown and prints it to the terminal
	public static void countdown(){
		System.out.println("Starting countdown...");
		for (int i = 0; i < 3; i++) {
			System.out.println(3-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
		}
		System.out.println("Go!");
	}

	// This method sets up a list of sentences to be called from. 
	// This should only be called once prior to getting sentences.
	private static void populateArrayList(){
		File f = new File("sentences.txt");
		sentenceCount = 0;
		try(Scanner fsc = new Scanner(f)){
			while(fsc.hasNextLine() && sentenceCount < 100){
				sentences[sentenceCount] = fsc.nextLine();
				sentenceCount++;
			}
		}
		catch(FileNotFoundException e){
			System.err.println("File not found: " + e.getMessage());
		}
	}

	// This chooses 1 of the 100 sentences in the list to return.
	public static String getSentence(){
		if (sentenceCount == 0) populateArrayList();
		int rand = (int)(Math.random() * sentenceCount);
		return sentences[rand];
	}

	// This returns the same sentence for the same integer given.
	public static String getSentence(int index){
		if (sentenceCount == 0) populateArrayList();
		return sentences[index % sentenceCount];
	}

	//  This returns the number of letters, spaces, and punctuations in a sentence.
	public static int lettersInSentence(String sent){
		return sent.length();
	}
	
	// This returns the number of words in a sentence
	public static int wordsInSentence(String sent){
		int spaceCount = 0;
		while(sent.indexOf(" ") > -1){
			spaceCount++;
			sent = sent.substring(sent.indexOf(" ")+1);
		}
		return ++spaceCount;
	}

	// This method does a letter by letter comparison of each word and returns the number of errors.
	public static int compareSentences(String given, String typed){
		int errors = 0;
		int len = Math.min(given.length(), typed.length());
		for (int i = 0; i < len; i++) {
			if (given.charAt(i) != typed.charAt(i)) errors++;
		}
		errors += Math.abs(given.length() - typed.length());
		return errors;
	}
}
