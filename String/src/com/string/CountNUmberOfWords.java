package com.string;

public class CountNUmberOfWords {
	

	    public static void main(String[] args) {

	        String str = "My name is Sauraksha";

	        String[] words = str.split(" ");

	        int count = words.length;

	        System.out.println("Total number of words: " + count);
	    }
	}

