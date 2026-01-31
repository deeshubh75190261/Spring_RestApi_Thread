package com.springboot.rest.dao;

/// Java Program to illustrate FILTER 
// & COLLECT Operations 
import java.io.*;
import java.util.*;
import java.util.stream.*;

// Main class 
public class GFG {

	// Main driver method
	public static void main(String[] args) {
		// Creating an ArrayList object of integer type
		ArrayList<Integer> al = new ArrayList<Integer>();

		// Inserting elements to ArrayList class object
		// Custom input integer numbers
		al.add(2);
		al.add(6);
		al.add(9);
		al.add(4);
		al.add(20);

		// First lets print the collection
		System.out.println("Printing the collection : " + al);

		// Printing new line for better output readability
		System.out.println();

		// Stream operations
		// 1. Getting the stream from this collection
		// 2. Filtering out only even elements
		// 3. Collecting the required elements to List
		List<Integer> ls = al.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
		List<Integer> ls1 = al.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());

		List<Integer> maplist = al.stream().map(i -> i + 6).collect(Collectors.toList());

		// Print the collection after stream operation
		// as stored in List object
		System.out.println("Printing the List after stream operation : " + ls);

		System.out.println("Printing the List after stream operation : " + ls1);

		System.out.println("Printing the List using map stream operation : " + maplist);
	}
}
