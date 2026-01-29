/*
 * Author:  
 * Date: 
 */

import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        boolean valid = false;

        System.out.println("What is your Class?: ");

        while (!valid) {
            String playerClass = sc.nextLine();
            playerClass = playerClass.toUpperCase();

            if (playerClass.equals("WIZARD") || playerClass.equals("WARRIOR") || playerClass.equals("ROGUE")) {
                playerClass = playerClass.substring(0, 1).toUpperCase() + playerClass.substring(1).toLowerCase();

                System.out.println("Your Class is: " + playerClass);
                valid = true;
                
            } else {
                System.out.println("Not a valid class, try again");
            }
        }
    }
}
