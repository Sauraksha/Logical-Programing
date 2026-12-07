package com.string;



public class DuplicateWord {

    public static void main(String[] args) {

        String str = "Java is easy and Java is powerful";

        String words[] = str.split(" ");

        System.out.println("Duplicate words are:");

        for (int i = 0; i < words.length; i++) {

            if (words[i].equals(" ")) {
                continue;
            }

            for (int j = i + 1; j < words.length; j++) {

                if (words[i].equalsIgnoreCase(words[j])) {

                    System.out.println(words[i]);
                    words[j] = "";
                    break;
                }
            }
        }
    }
}


