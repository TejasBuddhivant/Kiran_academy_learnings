package com.utility;

public class RandomNumberGenerator {
    public static int randomNumberGenerator() {
        // Minimum value is 1000, Maximum value is 9999
        int min = 1000;
        int max = 9999;
        // Generate a random number within the range using Math.random()
        // The formula is: min + (int)(Math.random() * ((max - min) + 1))
        int fourDigitNumber = min + (int)(Math.random() * ((max - min) + 1));
        System.out.println("Random 4-digit number (1000-9999): " + fourDigitNumber);
        return fourDigitNumber;
    }
}

