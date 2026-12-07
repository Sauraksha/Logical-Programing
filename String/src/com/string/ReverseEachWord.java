package com.string;


public class ReverseEachWord {

    public static void main(String[] args) {

        String str = "Java is easy";

        String words[] = str.split(" ");

        for (int i = 0; i < words.length; i++) {

            StringBuilder sb = new StringBuilder(words[i]);

            System.out.print(sb.reverse() + " ");
        }
    }
}



