package com.springboot.rest.dao;

import java.util.ArrayList;
import java.util.List;

public class ListTest {

	public static void main(String[] args) {

		List<Integer> arrList = new ArrayList<>();
		for (int i = 0; i < 5; i++) {
			arrList.add(i);
		}

		arrList.forEach(arr -> System.out.println("New List : " + arr));

		if (arrList.contains(1)) {
			System.out.println("\nTrue\n");
		}

		arrList.remove(0);

		arrList.forEach(System.out::println);
	}

}
