package com.string;



public class StringRotation {

    public static void main(String[] args) {

        String str1 = "ABCD";
        String str2 = "CDAB";

        // Check length and concatenate str1
        String str = str1 + str1;

        if (str1.length() == str2.length()
                && str.contains(str2)) {

            System.out.println("Strings are rotations");
        } else {
            System.out.println("Strings are not rotations");
        }
    }
}


