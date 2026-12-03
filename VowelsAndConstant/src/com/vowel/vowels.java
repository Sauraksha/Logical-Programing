package com.vowel;

public class vowels {
	
	    public static void main(String[] args) {

	        String str = "Sauraksha";

	        int vowelCount = 0;
	        int consonantCount = 0;

	        str = str.toLowerCase();

	        for (int i = 0; i < str.length(); i++) {

	            char ch = str.charAt(i);

	            if (ch >= 'a' && ch <= 'z') {

	                if (ch == 'a' || ch == 'e' || ch == 'i' ||
	                    ch == 'o' || ch == 'u') {

	                    vowelCount++;
	                }
	                else {
	                    consonantCount++;
	                }
	            }
	        }

	        System.out.println("Vowels: " + vowelCount);
	        System.out.println("Consonants: " + consonantCount);
	    }
	}
