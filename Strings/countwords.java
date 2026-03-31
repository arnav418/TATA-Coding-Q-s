package Strings;

public class countwords {
    public static void main(String[] args) {

        String str = "Java is fun";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            // check start of a word
            if ((i == 0 && str.charAt(i) != ' ') ||
                    (str.charAt(i) != ' ' && str.charAt(i - 1) == ' ')) {
                count++;
            }
        }

        System.out.println("Number of words: " + count);
    }
}
