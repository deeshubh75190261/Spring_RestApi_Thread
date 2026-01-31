package com.springboot.rest.dao;

import java.util.HashMap;
import java.util.Map;

public class TryMap {

	public static void main(String[] args) {

		Map<String, String> phoneticMap = new HashMap<>();
		phoneticMap.put("ek", "एक");
		phoneticMap.put("bharat", "भारत");
		phoneticMap.put("desh", "देश");

		// Iterate over entries
		for (Map.Entry<String, String> entry : phoneticMap.entrySet()) {
			String phoneticWord = entry.getKey();
			String marathiWord = entry.getValue();
			System.out.println("Phonetic Word: " + phoneticWord + ", Marathi Word: " + marathiWord);

			System.out.println(entry);
		}

		phoneticMap.forEach(
				(key, value) -> System.out.println("New Map Key " + key + " value of the new map is " + value));

	}

}
