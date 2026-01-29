/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        //String[] options = {"1","2","3","4","5","6","7","8","9","10"};
        String[] options = {"🎰","🍒","🍋","🍊","🍉","⭐","💎","🍀","🔔","7️⃣"};
        int money = 100, wins = 0, winStreak = 0;
        boolean stillPlaying = true;
        String[] machineData = {"  LOSE ", "", "xxx", "", "", ""};
        String[] top = new String[3],
                 mid = new String[3],
                 bot = new String[3];
        
        
        
        //Rules
        System.out.println("""
        Slot Machine Rules: 
        1. Each player starts with $100.
        2. Input a wager less than your total amount of money.
        3. The slot machine will roll 3 numbers from 1 to 10.
          a. If two numbers match, you double your money.
          b. If three numbers match, you triple your money.
          c. If none match, you lose your money.
        """);
        int n = options.length;
        System.out.println("Probablities:");
        System.out.println("3x Match: %" + (double)n / Math.pow(n, 3) * 100);
        System.out.println("2x Match: %" + (3.0 * n * (n-1)) / Math.pow(n, 3) * 100);
        System.out.println();
        
        
        //Play?
        while (true) {
            System.out.print("Would you like to play Slots? (y/n): ");
            String play = sc.nextLine();
            System.out.println();
            
            if (play.equalsIgnoreCase("y") || play.equalsIgnoreCase("yes")) break;
            else if (play.equalsIgnoreCase("n") || play.equalsIgnoreCase("no")) {
                System.out.println("You still have $" + money + ". Bye!");
                System.exit(0);
            } else System.out.println("Invalid input. Please try again.");
        }
        
        
        
        //Machine
        while (stillPlaying && money > 0){
            boolean twoMatch = false, threeMatch = false;
            int bet = 0;
            machineData[3] = "";
            
            //Bet amount
            System.out.println("You have $" + money);
            boolean valid = false;
            while (!valid) {
                System.out.print("How much would you like to bet?\n$");
                try {
                    bet = sc.nextInt();
                    sc.nextLine();
                    if (bet <= money && bet > 0) valid = true;
                    else System.out.println("Please enter a number between 1 and " + money + ".");
                }
                catch (Exception e) {
                    System.out.println("Please enter a number.");
                    sc.nextLine();
                }
            }
            
            
            //Put emojis in Machine
            for (int i = 0; i < 3; i++) {
                int index = (int)(Math.random() * options.length);
                top[i] = options[index];
                mid[i] = options[(index + 1) % options.length];
                bot[i] = (options[(index + 2) % options.length]);
                machineData[3] += String.valueOf(index);
            }
            /*for (int i=0;i<mid.length;i++) {
                mid[i] = "0";
            }*/
            
            
            //Find if you won
            if (mid[0].equals(mid[1]) && mid[0].equals(mid[2])) threeMatch = true; 
            else if(mid[0].equals(mid[1]) || mid[0].equals(mid[2]) || mid[1].equals(mid[2])) twoMatch = true;
            //if (top[0].equals(mid[1]) && mid[0].equals(bot[2]) || top[2].equals(mid[1]) && top[2].equals(bot[0])) threeMatch = true; 
            
            
            //Slot machine decorations
            if (threeMatch) {
                machineData[0] = "JACKPOT"; 
                machineData[2] = "ooo";
                wins++;
                winStreak++;
                money += bet * 3 - bet;
            } else if (twoMatch) {
                machineData[0] = "  WIN  "; 
                machineData[2] = "oxo";
                wins++;
                winStreak++;
                money += bet * 2 - bet;
            } else {
                machineData[0] = " LOSEᴖ̈ "; 
                machineData[2] = "xxx";
                winStreak = 0;
                money -= bet;
            }
            
            //Wins & Winstreak
            machineData[1] = "";
            machineData[5] = "";
            
            int zeroPlaceHolder = 2 - String.valueOf(wins).length();
            for (int i=0;i<zeroPlaceHolder;i++) {
                machineData[1] += "0";
            }
            machineData[1] += String.valueOf(wins);
            zeroPlaceHolder = 2 - String.valueOf(winStreak).length();
            for (int i=0;i<zeroPlaceHolder;i++) {
                machineData[5] += "0";
            }
            machineData[5] += String.valueOf(winStreak);
            
            for (int i=0;i<(11-(machineData[1].length() + machineData[5].length()))*4;i++){
                machineData[1] += ":";
            }
            
            //Money
            machineData[4] = "";
            zeroPlaceHolder = 4 - String.valueOf(money).length();
            for (int i=0;i<zeroPlaceHolder;i++) {
                machineData[4] += "0";
            }
            machineData[4] += String.valueOf(money);
            for (int i=0;i<(11-machineData[4].length())*4;i++){
                machineData[4] += ":";
            }
            
            
            //Print Machine
            System.out.println();
            System.out.println("      .-------.");
            System.out.println("   oO{-" + machineData[0] + "-}Oo");
            System.out.println("   .=============. __");
            System.out.println("   | [" + top[0] + "] [" + top[1] + "] [" + top[2] + "] |(  )");
            System.out.println("   | -------------- | ||");
            System.out.println("   | [" + mid[0] + "] [" + mid[1] + "] [" + mid[2] + "] | ||");
            System.out.println("   | -------------- | ||");
            System.out.println("   | [" + bot[0] + "] [" + bot[1] + "] [" + bot[2] + "] | ||");
            System.out.println("   |                |_||");
            System.out.println("   | --- " + machineData[1] + machineData[5] + " |--'");
            System.out.println("   | " + machineData[2] + " " + machineData[3] + "::::::: |");
            System.out.println("   | $$$ " + machineData[4] + " |");
            System.out.println("   |                |");
            System.out.println("   |      __ ===    |");
            System.out.println("   |_____/__\\_______|");
            System.out.println("  /##################\\");
            System.out.println(" /####################\\");
            System.out.println("|#JGS##################|");
            System.out.println();
            
            
            //Add winnings
            String matching = "";
            if (mid[0].equals(mid[1])) matching = mid[0];
            else if (mid[0].equals(mid[2])) matching = mid[0];
            else matching = mid[1];
            
            if (threeMatch) {
                System.out.println("JACKPOT! You won TRIPLE your bet! (3 x " + mid[0] + ")");
            } else if (twoMatch) {
                System.out.println("Nice! You won DOUBLE your bet! (2 x " + matching + ")");
            } else {
                System.out.println("No matches, you lost your bet.");
            }
            
            
            // Play again? 
                if (money > 0) {
                    valid = false;
                    while (!valid){
                        System.out.print("Play again? (y/n): ");
                        String again = sc.nextLine();
                        if (again.equalsIgnoreCase("n") || again.equalsIgnoreCase("no")) {
                            stillPlaying = false;
                            valid = true;
                        } else if (again.equalsIgnoreCase("y") || again.equalsIgnoreCase("yes")) valid = true;
                        else System.out.println("Invalid input. Please try again.");
                    }
                }
            }
        
        if (money > 0) System.out.println("Game over! You walked away with $" + money + ".");
        if (money == 0) System.out.println("Game over! You ran out of money!");
    }
}
