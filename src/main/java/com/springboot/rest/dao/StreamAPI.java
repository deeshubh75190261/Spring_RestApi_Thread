package com.springboot.rest.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamAPI {

	public static void main(String[] args) {

		System.out.println("\n/////////////////////////////////////////////////\n");

		// 1 type
		Stream<Object> emptStream = Stream.empty();

		// 2 type
		String[] names = { "Deepak", "Suhas", "Nitin", "Amol", "Amit", "Swapnil" };
		Stream<String> stream1 = Stream.of(names);
		stream1.forEach(str -> {
			System.out.println(str);
		});

		// ==============================================

		// 3 type
		Stream<Object> objStream = Stream.builder().build();

		// ==============================================

		// 4 type
		System.out.println("\n/////////////////////////////////////////////////\n");
		List<String> list2 = new ArrayList<>();
		list2.add("Patil");
		list2.add("Kolhe");
		list2.add("Jadhav");
		list2.add("Kamble");
		list2.add("Naik");
		list2.add("Sonar");

		Stream<String> stream2 = list2.stream();

		Stream<List<String>> stream3 = Stream.of(list2);

		stream2.forEach(atr -> {
			System.out.println(atr);
		});

		System.out.println();
		stream3.forEach(str1 -> {
			System.out.println(str1);
		});
		System.out.println();
		list2.stream().forEach(str -> {
			System.out.println(str);
		});
		System.out.println("/////////////////////////////////////////deee/");
		list2.forEach(System.out::println);
		System.out.println();
		System.out.println("//////////////////////////////////////////");

		// ==============================================

	}
}
