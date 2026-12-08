package com.string;



public class CountUpperLower {

    public static void main(String[] args) {

        String str = "Java Programming";

        int upper = 0;
        int lower = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isUpperCase(ch)) {
                upper++;
            }
            else if (Character.isLowerCase(ch)) {
                lower++;
            }
        }

        System.out.println("Uppercase characters: " + upper);
        System.out.println("Lowercase characters: " + lower);
    }
}


