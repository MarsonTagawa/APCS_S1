/*
 * Author:  Marson Tagawa
 * Date: 9/7
 */

import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        boolean valid = false;
        boolean done = false;
        String characterName;
        String characterTitle;

        System.out.println("What is your Name?: ");
        characterName = sc.nextLine();

        System.out.println("What is your Character Title?: ");
        characterTitle = sc.nextLine();

        System.out.println("What is your Class?: ");

        String playerClass = "";
        while (!valid) {
            playerClass = sc.nextLine().toUpperCase();

            if (playerClass.equals("WIZARD") || playerClass.equals("WARRIOR") || playerClass.equals("ROGUE")) {
                playerClass = playerClass.substring(0, 1).toUpperCase() + playerClass.substring(1).toLowerCase();
                System.out.println("Your Class is: " + playerClass);
                valid = true;
            } else {
                System.out.println("Not a valid class, try again");
            }
        }

        System.out.println("Select Your Traits: ");

        int strength = 0;
        int dexterity = 0;
        int intelligence = 0;
        int charisma = 0;

        int upgradePoints = 20;

        while (!done && upgradePoints > 0) {
            printTrait("Strength", strength);
            printTrait("Dexterity", dexterity);
            printTrait("Intelligence", intelligence);
            printTrait("Charisma", charisma);

            System.out.println("Points left: " + upgradePoints);
            System.out.println("What would you like to upgrade?");

            String playerTrait = "";
            valid = false;

            while (!valid) {
                playerTrait = sc.nextLine().toUpperCase();

                if (playerTrait.equals("STRENGTH") || playerTrait.equals("DEXTERITY") ||
                    playerTrait.equals("INTELLIGENCE") || playerTrait.equals("CHARISMA")) {
                    valid = true;
                } else {
                    System.out.println("Not a valid trait, try again");
                }
            }

            System.out.println("How many points would you like to add?");
            int playerTraitPoints = sc.nextInt();
            sc.nextLine();

            if (playerTraitPoints <= upgradePoints) {
                if (playerTrait.equals("STRENGTH") && strength + playerTraitPoints <= 10) {
                    strength += playerTraitPoints;
                    upgradePoints -= playerTraitPoints;
                } else if (playerTrait.equals("DEXTERITY") && dexterity + playerTraitPoints <= 10) {
                    dexterity += playerTraitPoints;
                    upgradePoints -= playerTraitPoints;
                } else if (playerTrait.equals("INTELLIGENCE") && intelligence + playerTraitPoints <= 10) {
                    intelligence += playerTraitPoints;
                    upgradePoints -= playerTraitPoints;
                } else if (playerTrait.equals("CHARISMA") && charisma + playerTraitPoints <= 10) {
                    charisma += playerTraitPoints;
                    upgradePoints -= playerTraitPoints;
                } else {
                    System.out.println("Cannot assign more than 10 points to one trait.");
                }
            } else {
                System.out.println("Not enough points available.");
            }

            System.out.println("Finish? (Y/N)");
            String finish = sc.nextLine().toUpperCase();
            if (finish.equals("Y") || finish.equals("YES")) {
                done = true;
            }
        }

        System.out.println("\nCharacter Created:");
        System.out.println(characterName + " " + characterTitle);
        System.out.println("Class: " + playerClass);
        System.out.println("Strength: " + strength);
        System.out.println("Dexterity: " + dexterity);
        System.out.println("Intelligence: " + intelligence);
        System.out.println("Charisma: " + charisma);
    }

    // Method to print traits with a bar
    static void printTrait(String name, int value) {
        System.out.print(name + " (" + value + "/10): ");
        for (int i = 0; i < 10; i++) {
            if (i < value) System.out.print("O");
            else System.out.print("-");
        }
        System.out.println();
    }
}
