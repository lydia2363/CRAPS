// Name: Lydia Girma
// Date: 6/10/2024
// Program: CRAPS.java
// Program Description:
// This program simulates the dice game CRAPS.
// The player rolls two dice and wins or loses based on the resulting total.
// The game also tracks wins, losses, and major wins for doubles on a point.

import java.util.Random;
import java.util.Scanner;

public class CRAPS{

    private static final int MIN_DICE_VALUE = 1;
    private static final int MAX_DICE_VALUE = 6;
    private static final int MAX_ROUNDS = 100;
    private static final int WINS_INDEX = 0;
    private static final int LOSSES_INDEX = 1;
    private static final int MAJOR_WINS_INDEX = 2;

    // Inputs:
    // - The player's name entered at the start of the game
    // - The player's response to continue playing after each round
    //
    // Outputs:
    // - The dice roll values and the game result for each round
    // - A final summary of wins, losses, and major wins

    public static void printDice(int number) {
        String[] diceFaces = {
            "-----\n|   |\n| * |\n|   |\n-----", // 1
            "-----\n| * |\n|   |\n| * |\n-----", // 2
            "-----\n| * |\n| * |\n| * |\n-----", // 3
            "-----\n|* *|\n|   |\n|* *|\n-----", // 4
            "-----\n|* *|\n| * |\n|* *|\n-----", // 5
            "-----\n|* *|\n|* *|\n|* *|\n-----"  // 6
        };

        if (number >= MIN_DICE_VALUE && number <= MAX_DICE_VALUE) {
            System.out.println(diceFaces[number - 1]);
        } else {
            System.out.println("Invalid dice number " + number);
        }
    }

    public static int[] diceRoll() {
        Random random = new Random();
        int diceOne = random.nextInt(MAX_DICE_VALUE) + MIN_DICE_VALUE;
        printDice(diceOne);

        int diceTwo = random.nextInt(MAX_DICE_VALUE) + MIN_DICE_VALUE;
        printDice(diceTwo);

        int total = diceOne + diceTwo;
        System.out.println("You rolled: " + diceOne + " and " + diceTwo + " = " + total);

        return new int[] {diceOne, diceTwo, total};
    }

    public static int determineDiceRoll(int point, int[] finalStats) {
        int result;
        int diceOne = 0;
        int diceTwo = 0;

        do {
            int[] rollCount = diceRoll();
            diceOne = rollCount[0];
            diceTwo = rollCount[1];
            result = rollCount[2];
        } while (result != point && result != 7);

        if (result == 7) {
            System.out.println("You rolled a 7. You lost the game :( ");
            finalStats[LOSSES_INDEX]++;
            return 0;
        } else {
            System.out.println("You rolled the point! You win the game :) ");
            finalStats[WINS_INDEX]++;
        }

        if (diceOne == diceTwo && diceOne + diceTwo == point) {
            System.out.println("Congratulations! You rolled doubles! Major win!");
            finalStats[MAJOR_WINS_INDEX]++;
        }

        return 1;
    }

    public static void main(String[] args) {
        int rounds = 0;
        int[] finalStats = new int[3];
        int[] diceOneData = new int[MAX_ROUNDS];
        int[] diceTwoData = new int[MAX_ROUNDS];
        String[] diceResults = new String[MAX_ROUNDS];

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        if (name.isEmpty()) {
            System.out.println("Username cannot be empty. Please enter a valid name.");
            scanner.close();
            return;
        }

        System.out.println("Welcome, " + name + "! Let's play a dice game.");

        boolean keepPlaying = true;

        while (keepPlaying && rounds < MAX_ROUNDS) {
            int[] total = diceRoll();
            diceOneData[rounds] = total[0];
            diceTwoData[rounds] = total[1];

            int points = total[2];

            if (points == 2 || points == 3 || points == 12) {
                System.out.println("CRAPS! You lose the game.");
                diceResults[rounds] = "CRAPS Loss";
                finalStats[LOSSES_INDEX]++;
            } else if (points == 7 || points == 11) {
                System.out.println("NATURAL! You win the game.");
                diceResults[rounds] = "NATURAL Win";
                finalStats[WINS_INDEX]++;
            } else {
                System.out.println("POINT is set to " + points + ". Keep rolling until you hit the point again to win, or roll a 7 to lose.");
                diceResults[rounds] = "POINT " + points;

                int overall = determineDiceRoll(points, finalStats);
                if (overall == 1) {
                    diceResults[rounds] = "POINTS: " + points + " Win";
                } else {
                    diceResults[rounds] = "POINTS: " + points + " Loss";
                }
            }

            rounds++;

            System.out.print("Do you want to play again? (yes/no): ");
            String continueGamePlay = scanner.nextLine();
            keepPlaying = continueGamePlay.equalsIgnoreCase("yes") || continueGamePlay.equalsIgnoreCase("y");
        }

        if (rounds >= MAX_ROUNDS) {
            System.out.println("Maximum rounds reached. Ending game.");
        } else if (!keepPlaying) {
            System.out.println("Thanks for playing! Goodbye!");
        }

        System.out.println("\nGame Summary for " + name + ":");
        System.out.println("Total rounds played: " + rounds);
        System.out.println("Total wins: " + finalStats[WINS_INDEX]);
        System.out.println("Total losses: " + finalStats[LOSSES_INDEX]);
        System.out.println("Total major wins (doubles on point): " + finalStats[MAJOR_WINS_INDEX]);

        System.out.println("\nDetailed Round Results:");
        for (int roundIndex = 0; roundIndex < rounds; roundIndex++) {
            System.out.println("Round " + (roundIndex + 1) + ": Dice 1 = " + diceOneData[roundIndex]
                    + ", Dice 2 = " + diceTwoData[roundIndex] + " => " + diceResults[roundIndex]);
        }

        scanner.close();
    }
}
