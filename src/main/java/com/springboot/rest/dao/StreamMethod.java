package com.springboot.rest.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethod {

	public static void main(String[] args) {

		List<String> names = new ArrayList<>();
		names.add("Kolhapur");
		names.add("Pune");
		names.add("Pandharpur");
		names.add("Mumbai");
		names.add("Banglore");

		List<String> cities = names.stream().filter(city -> city.startsWith("P")).collect(Collectors.toList());
		cities.forEach(city -> {
			System.out.println(city);
		});

		System.out.println("--------------------------");
		cities.forEach(System.out::println);

		// -------------------------------------

		System.out.println("\n===============================\n");
		List<Integer> numbers = new ArrayList<>();
		numbers.add(4);
		numbers.add(15);
		numbers.add(6);
		numbers.add(86);
		numbers.add(9);

		// 1st way
//		List<Integer> squres = numbers.stream().map(num -> num * num).collect(Collectors.toList());
//		squres.forEach(num -> {
//			System.out.println(num);
//		});

		// 2nd way
		numbers.stream().map(num -> num * num).forEach(squre -> {
			System.out.println("Squre :" + squre);
		});
		System.out.println("******************");
		numbers.stream().map(num -> num * num).forEach(System.out::println);
		System.out.println("******************");

		System.out.println("\n===============================\n");

		numbers.forEach(System.out::println);

		System.out.println("\n===============================\n");

		numbers.stream().sorted().forEach(System.out::println);

		System.out.println("\n===============================\n");

		List<String> namess = new ArrayList<>();

		namess.add("John");
		namess.add("Jane");
		namess.add("John");
		namess.add("Alice");

		namess.stream().distinct().sorted().forEach(System.out::println);

	}

}
