package com.string;

public class ReverseString {
	

	    public static void main(String[] args) {

	        String str = "hi i am sauraksha";

	        String[] words = str.split(" ");

	        for (int i = words.length - 1; i >= 0; i--) {

	            System.out.print(words[i] + " ");
	        }
	    }
	}

