package com.string;



public class ASCIIValue {

    public static void main(String[] args) {

        String str = "JAVA";

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            int ascii = (int) ch;

            System.out.println(ch + " = " + ascii);
        }
    }
}



