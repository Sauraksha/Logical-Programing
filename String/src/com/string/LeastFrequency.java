package com.string;



public class LeastFrequency {

    public static void main(String[] args) {

        String str = "success";

        int min = str.length();
        char ch = ' ';

        for (int i = 0; i < str.length(); i++) {

            int count = 0;

            for (int j = 0; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count < min) {
                min = count;
                ch = str.charAt(i);
            }
        }

        System.out.println("Character: " + ch);
        System.out.println("Frequency: " + min);
    }
}


