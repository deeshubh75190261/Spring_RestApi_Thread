package com.springboot.rest.dao;

import java.util.ArrayList;
import java.util.List;

public class RemoveSpecialChar {
    public static List<String> removeCommaFromString(String[] finalPhoneticEnglish) {
        List<String> finalPhoneticEnglishNew = new ArrayList<>();
        try {
            for (String word : finalPhoneticEnglish) {
                // Check and remove commas, periods, and handle empty string
                if (word.contains(",") || word.contains(".")) {
                    word = word.replaceAll("[.,]", "");
                }

                // Check if word is empty after replacements
                if (!word.isEmpty()) {
                    finalPhoneticEnglishNew.add(word);
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return finalPhoneticEnglishNew;
    }

    public static void main(String[] args) {
        // Example usage
        String[] inputArray = {"Kelay,.", "Hello", "World.", ""};
        List<String> result = removeCommaFromString(inputArray);
        System.out.println("Result: " + result);
    }
}
