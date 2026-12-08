package com.string;

public class CountAlphabetCharacterSpecialSymbol {



    public static void main(String[] args) {

        String str = "Java@123#Hello!";

        int alphabet = 0;
        int digit = 0;
        int special = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isLetter(ch)) {
                alphabet++;
            }
            else if (Character.isDigit(ch)) {
                digit++;
            }
            else {
                special++;
            }
        }

        System.out.println("Alphabets: " + alphabet);
        System.out.println("Digits: " + digit);
        System.out.println("Special characters: " + special);
    }
}


