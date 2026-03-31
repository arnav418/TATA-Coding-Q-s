package Strings;

public class largestword {
    public static void main(String[] args) {

        String str = "Java is a powerful language";

        String word = "";
        String longest = "";

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != ' ') {
                word += str.charAt(i);
            } else {
                if (word.length() > longest.length()) {
                    longest = word;
                }
                word = "";
            }
        }

        // check last word
        if (word.length() > longest.length()) {
            longest = word;
        }

        System.out.println("Longest word: " + longest);
    }
}
