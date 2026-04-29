package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Demonstrates custom sorting based on absolute values using a lambda comparator.
 */
public class RankingLauncherApp {

    public static void main(String[] args) {
        // Initialize the list of athlete results
        List<Integer> results = new ArrayList<>(Arrays.asList(-5, 3, -2, 7, 0));

        // Define a lambda comparator
        // We compare the absolute values of 'a' and 'b'
        // Integer.compare returns -1, 0, or 1 based on the comparison
        Comparator<Integer> absoluteComparator = Comparator.comparingInt(Math::abs);

        // Sort the list using our custom rule
        results.sort(absoluteComparator);

        // Display the sorted ranking
        System.out.println("Sorted results (by absolute power): " + results);
    }
}