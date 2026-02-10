package com.yurii.pavlenko;

import java.util.Arrays;

/**
 * RaceResults: Manages athletic competition race timing data.
 * Utilizes the Arrays utility class for efficient data sorting
 * and formatted string representation of results.
 */
public class RaceResults {
    public static void main(String[] args) {
        // Create an array of integers representing race times in seconds
        int[] raceTimes = {7, 2, 9, 4, 1};

        // Sort the array in ascending order (from fastest to slowest)
        Arrays.sort(raceTimes);

        // Output the sorted results as a formatted string
        System.out.println(Arrays.toString(raceTimes));
    }
}