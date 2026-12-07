package com.string;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {

		String str1 = "listen";
		String str2 = "silent";

		// Convert strings into character arrays
		char ch1[] = str1.toCharArray();
		char ch2[] = str2.toCharArray();

		// Sort both character arrays
		Arrays.sort(ch1);
		Arrays.sort(ch2);

		// Compare both arrays
		if (Arrays.equals(ch1, ch2)) {
			System.out.println("Strings are Anagrams");
		} else {
			System.out.println("Strings are not Anagrams");
		}

	}
}
