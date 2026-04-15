package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Birthday {
    public static void main(String[] args) {

            // STEP 1: Store the input date as a String
            String input = "01/10/1990";

            // STEP 2: Formatter for input (dd/MM/yyyy)
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            // STEP 3: Formatter for output (dd-MM-yyyy)
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

            // STEP 4: Convert String to LocalDate
            LocalDate birthday = LocalDate.parse(input, inputFormatter);

            // STEP 5: Format date into required pattern
            String formattedDate = birthday.format(outputFormatter);

            // STEP 6: Print final result
            System.out.println("This is my birthday " + formattedDate);
        }
    }




