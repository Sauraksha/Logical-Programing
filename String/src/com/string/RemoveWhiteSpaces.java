package com.string;



public class RemoveWhiteSpaces {

    public static void main(String[] args) {

        String str = "Java is a programming language";

        String result = str.replaceAll("\\s", "");

        System.out.println("Original String: " + str);
        System.out.println("After removing spaces: " + result);
    }
}


