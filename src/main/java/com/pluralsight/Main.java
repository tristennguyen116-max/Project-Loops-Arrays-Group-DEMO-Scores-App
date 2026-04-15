package com.pluralsight;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Allows and Create User Input
        Scanner input = new Scanner(System.in);

        // Prompt Question for User to Input variables
        System.out.println("====== Welcome to Score Masters! =======");
        System.out.println("Please enter the numbers of the Player's Scores you wish to add. ");
        int size = input.nextInt();
        // Array size = Actual Data Count
        int[] scores = new int[size];

        int totalPass = 0;
        int sum = 0;
        // Always Track Real Data using a Variable like
        int count = 0; // Track Actual Number of Scores

        // Input Scores
        // Repeat something size number of times, starting from 0
        for (int i = 0; i < size; i++) {

            // After User Input Amount, User is able to Input Scores or End using -1
            System.out.print("Enter score (or -1 to stop): ");
            int score = input.nextInt();

            // This is an Example of a Break to the Loop
            if (score == -1) { // Value cannot be Empty!
                break;
            }
            // This is an Example of Using Continue to the Loop
            if (score < 0 || score > 100) { // If Value was over 100
                System.out.println("Invalid Score, Please Try Again.");
                i--;
                continue;
            }

            scores[i] = score;
            count++; // count valid score
        }

        if (count == 0) {
            System.out.println("No scores entered, Goodbye...");
            return;
            // if (count == 0): User did NOT enter any valid scores=
            // count == 0: Users entered only invalid values or no real scores were saved

        }

        int highest = scores[0];

        // This is a For-Loop + Array Example
        // Array from start to finish (but only up to Valid Scores)
        // Process only Valid Scores
        for (int i = 0; i < count; i++) {
            int score = scores[i];

            // int i = 0, Start at index 0
            //First element of array
            //i < count, Keep looping while i is less than count
            //Stops before reaching invalid or unused elements
            //i++, After each loop, increase i by 1
            //Moves to next index
            // int score = scores[i]; (Take the value stored in the array at position i and put it into score)
            // count instead of scores.length: User may stop early
            //Some array slots might be empty (0 or unused)

            sum += score;
            if (score > 60) {
                totalPass++;
                // Adds the current score to the running total (sum)
                // Keeps updating the total as the loop runs
            }

            if (score > highest) {
                highest = score;
            }
        }

        // Averages Calculation
        double average = (double) sum / count;

        System.out.println("\nResults:");
        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest);
        System.out.println("Passed: " + totalPass);

        input.close();
    }
}