/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.*;

class starter {
    public static String getObject() {
        int r = (int)(Math.random() * 3);
        if (r == 0) return "rock";
        if (r == 1) return "paper";
        return "scissors";
    }

    public static int compare2(String p1, String p2) {

        if (p1.equals(p2)) return 0;

        if (p1.equals("rock") && p2.equals("scissors")) return 1;
        if (p1.equals("scissors") && p2.equals("paper")) return 1;
        if (p1.equals("paper") && p2.equals("rock")) return 1;

        return 2;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Rock Paper Scissors Game!");
        
        while (true) {
            System.out.print("\nWould you like to play? (yes/no/done): ");
            String choice = sc.nextLine().toLowerCase();

            if (choice.equals("done")) {
                System.out.println("Goodbye!");
                break;
            }

            else if (choice.equals("yes")) {

                String userObj = "";
                while (true) {
                    System.out.print("Choose rock, paper, or scissors: ");
                    userObj = sc.nextLine().toLowerCase();

                    if (userObj.equals("rock") || userObj.equals("paper") || userObj.equals("scissors"))
                        break;

                    System.out.println("Invalid choice! Please type rock, paper, or scissors.");
                }

                String compObj = getObject();
                System.out.println("Computer chose: " + compObj);

                int result = compare2(userObj, compObj);

                if (result == 0)
                    System.out.println("It's a tie!");
                else if (result == 1)
                    System.out.println("You win!");
                else
                    System.out.println("Computer wins!");
            }

            else if (choice.equals("no")) {

                System.out.print("How many games should the computer play? ");
                int games = sc.nextInt();
                sc.nextLine();

                int p1Wins = 0;
                int p2Wins = 0;
                int ties = 0;

                for (int i = 0; i < games; i++) {
                    String p1 = getObject();
                    String p2 = getObject();

                    int result = compare2(p1, p2);

                    if (result == 0) ties++;
                    else if (result == 1) p1Wins++;
                    else p2Wins++;
                }

                System.out.println("\n=== Computer vs Computer Summary ===");
                System.out.println("Player 1 wins: " + p1Wins);
                System.out.println("Player 2 wins: " + p2Wins);
                System.out.println("Ties: " + ties);
            }

            else {
                System.out.println("Please type yes, no, or done.");
            }
        }
    }
}
