package com.string;

;

public class LeastFrequentChar {

    public static void main(String[] args) {

        String str = "programming";

        int min = str.length();
        char result = ' ';

        for (int i = 0; i < str.length(); i++) {

            int count = 0;

            for (int j = 0; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count < min) {
                min = count;
                result = str.charAt(i);
            }
        }

        System.out.println("Least frequent character: " + result);
        System.out.println("Frequency: " + min);
    }
}


