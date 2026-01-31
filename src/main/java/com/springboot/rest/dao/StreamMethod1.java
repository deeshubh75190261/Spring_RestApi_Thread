package com.springboot.rest.dao;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethod1 {

	public static void main(String[] args) {

//		List<Integer> list1=List.Of(2,4,6,9,11,16,15);
		System.out.println();
		List<Integer> list1 = new ArrayList<>(Arrays.asList(2, 4, 6, 9, 11, 16, 15));

		System.out.println("List 1 is : " + list1);
		System.out.println("");

		List<Integer> list2 = new ArrayList<>();

		for (Integer i : list1) {
//			System.out.println(i);

			if (i % 2 == 0) {
				list2.add(i);
			}
		}
		System.out.println();
		System.out.println("List 2 even list is :" + list2 + "\n");
		System.out.println("Using STREAM API \n");

		list2 = list1.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());

		System.out.println("New collected list is  :" + list2 + "\n");

		System.out.println("//////////////////////////////////////////");
		
		
		
		

	}

}
