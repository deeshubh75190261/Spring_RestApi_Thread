package com.springboot.rest.dao;

import java.util.Iterator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.sf.json.JSONObject;

public class Test_Class {
	public static final Logger log = LogManager.getLogger(Test_Class.class);

	public static void main(String[] args) {

		log.info("Inside foundWhichLanguage() :");

		try {
			JSONObject languageWithPercentage = new JSONObject();
			languageWithPercentage.put("English", "90.0");
			languageWithPercentage.put("Marathi", "96.10");
			languageWithPercentage.put("Hindi", "96.25");

			Iterator<String> keys = languageWithPercentage.keys();
			String highestLanguage = "";
			double highestScore = -1;

			while (keys.hasNext()) {
				String key = keys.next();
				double score = Double.parseDouble(languageWithPercentage.getString(key));

				if (score > highestScore) {
					highestScore = score;
					highestLanguage = key;
				}
			}

			log.info(highestLanguage + " has the highest score of " + highestScore + "%.");

		} catch (Exception e) {
			log.error("Error In : foundWhichLanguage :", e);
		}

	}

}
