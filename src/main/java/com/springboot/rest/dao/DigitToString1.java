package com.springboot.rest.dao;

import java.util.Scanner;

public class DigitToString1 {

	private static final String[] units = { "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
			"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen",
			"Nineteen" };

	private static final String[] tens = { "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty",
			"Ninety" };

	private static final String[] scales = { "", "Thousand", "Lakh", "Crore" };

	public static String convertToWords(int number) {
		if (number == 0) {
			return "Zero";
		}

		StringBuilder words = new StringBuilder();

		// Handle Crores
		if (number >= 10000000) {
			words.append(convertToWords(number / 10000000)).append(" ").append(scales[3]).append(" ");
			number %= 10000000;
		}

		// Handle Lakhs
		if (number >= 100000) {
			words.append(convertToWords(number / 100000)).append(" ").append(scales[2]).append(" ");
			number %= 100000;
		}

		// Handle Thousands
		if (number >= 1000) {
			words.append(convertToWords(number / 1000)).append(" ").append(scales[1]).append(" ");
			number %= 1000;
		}

		// Handle Hundreds
		if (number >= 100) {
			words.append(convertToWords(number / 100)).append(" Hundred ");
			number %= 100;
		}

		// Handle Tens and Units
		if (number >= 20) {
			words.append(tens[number / 10]).append(" ");
			number %= 10;
		}

		if (number > 0) {
			words.append(units[number]).append(" ");
		}

		return words.toString().trim();
	}

	public static void main(String[] args) {

		try {
			Scanner sc = new Scanner(System.in);
			Boolean flag = true;
			while (flag) {
				System.out.println("**************************************");
				System.out.println("Please enter the value : ");
				System.out.println("**************************************\n");
				int number = sc.nextInt();
				System.out.println();
				System.out.println(number + " in words: " + convertToWords(number) + "\n");
				
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
