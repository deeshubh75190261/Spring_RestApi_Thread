package com.springboot.rest.dao;

import java.util.HashMap;
import java.util.Map;

public class PhoneticToMarathiConverter {

    private Map<String, String> phoneticToMarathiMap;
    private Map<String, String> phoneticToMarathiMapMatra;

    public PhoneticToMarathiConverter() {
        initializePhoneticToMarathiMaps();
    }

    private void initializePhoneticToMarathiMaps() {
        phoneticToMarathiMap = new HashMap<>();
        phoneticToMarathiMap.put("k", "क");
        phoneticToMarathiMap.put("kh", "ख");
        phoneticToMarathiMap.put("g", "ग");
        phoneticToMarathiMap.put("gh", "घ");
        phoneticToMarathiMap.put("ch", "च");
        phoneticToMarathiMap.put("chh", "छ");
        phoneticToMarathiMap.put("j", "ज");
        phoneticToMarathiMap.put("jh", "झ");
        phoneticToMarathiMap.put("t", "त");
        phoneticToMarathiMap.put("th", "थ");
        phoneticToMarathiMap.put("d", "द");
        phoneticToMarathiMap.put("dh", "ध");
        phoneticToMarathiMap.put("n", "न");
        phoneticToMarathiMap.put("p", "प");
        phoneticToMarathiMap.put("ph", "फ");
        phoneticToMarathiMap.put("b", "ब");
        phoneticToMarathiMap.put("bh", "भ");
        phoneticToMarathiMap.put("m", "म");
        phoneticToMarathiMap.put("y", "य");
        phoneticToMarathiMap.put("r", "र");
        phoneticToMarathiMap.put("l", "ल");
        phoneticToMarathiMap.put("v", "व");
        phoneticToMarathiMap.put("sh", "श");
        phoneticToMarathiMap.put("s", "स");
        phoneticToMarathiMap.put("h", "ह");
        phoneticToMarathiMap.put("ksh", "क्ष");
        phoneticToMarathiMap.put("tra", "त्र");
        phoneticToMarathiMap.put("jn", "ज्ञ");
        phoneticToMarathiMap.put("ru", "ऋ");
        phoneticToMarathiMap.put("tt", "त्त");
        phoneticToMarathiMap.put("kk", "क्क");
        phoneticToMarathiMap.put("ll", "ल्ल");
        phoneticToMarathiMap.put("pr", "प्र");
        phoneticToMarathiMap.put("in", "इं");
        phoneticToMarathiMap.put("co", "कॉ");

        phoneticToMarathiMapMatra = new HashMap<>();
        phoneticToMarathiMapMatra.put("a", "ा");
        phoneticToMarathiMapMatra.put("an", "ं");
        phoneticToMarathiMapMatra.put("h", "ः");
        phoneticToMarathiMapMatra.put("'", "ऽ");
        phoneticToMarathiMapMatra.put("", "्");
        phoneticToMarathiMapMatra.put("a", "ा");
        phoneticToMarathiMapMatra.put("i", "ि");
        phoneticToMarathiMapMatra.put("u", "ु");
        phoneticToMarathiMapMatra.put("o", "ो");
        phoneticToMarathiMapMatra.put("e", "े");
        phoneticToMarathiMapMatra.put("tra", "ञ");
        phoneticToMarathiMapMatra.put("ru", "ृ");
        phoneticToMarathiMapMatra.put("ai", "ै");
        phoneticToMarathiMapMatra.put("ee", "ी");
        phoneticToMarathiMapMatra.put("oo", "ू");
        phoneticToMarathiMapMatra.put("ru", "ॄ");
        phoneticToMarathiMapMatra.put("n", "़");
        phoneticToMarathiMapMatra.put("au", "ौ");
        phoneticToMarathiMapMatra.put("on", "ँ");
    }

    // Method to convert phonetic text to Marathi text
    public String convertToMarathi(String phoneticText) {
        StringBuilder marathiText = new StringBuilder();
        int len = phoneticText.length();
        int i = 0;
        while (i < len) {
            // Check for conjuncts first (length 3 and 2)
            if (i + 3 <= len) {
                String conjunct3 = phoneticText.substring(i, i + 3);
                if (phoneticToMarathiMap.containsKey(conjunct3)) {
                    marathiText.append(phoneticToMarathiMap.get(conjunct3));
                    i += 3;
                    continue;
                }
            }
            if (i + 2 <= len) {
                String conjunct2 = phoneticText.substring(i, i + 2);
                if (phoneticToMarathiMap.containsKey(conjunct2)) {
                    marathiText.append(phoneticToMarathiMap.get(conjunct2));
                    i += 2;
                    continue;
                }
            }

            // Check for individual characters
            String currentChar = phoneticText.substring(i, i + 1);
            if (phoneticToMarathiMap.containsKey(currentChar)) {
                marathiText.append(phoneticToMarathiMap.get(currentChar));
            } else {
                marathiText.append(currentChar); // If not found, append the original character
            }

            // Check for matras (length 1)
            if (i + 1 < len) {
                String matra = phoneticText.substring(i + 1, i + 2);
                if (phoneticToMarathiMapMatra.containsKey(matra)) {
                    marathiText.append(phoneticToMarathiMapMatra.get(matra));
                    i++; // Skip the next character as it's part of the matra
                }
            }

            i++;
        }
        return marathiText.toString();
    }

    public static void main(String[] args) {
        PhoneticToMarathiConverter converter = new PhoneticToMarathiConverter();
        String phoneticText = "karmachari"; // Example phonetic text
        String marathiText = converter.convertToMarathi(phoneticText);
        System.out.println("Phonetic Text: " + phoneticText);
        System.out.println("Marathi Text: " + marathiText);
    }
}
