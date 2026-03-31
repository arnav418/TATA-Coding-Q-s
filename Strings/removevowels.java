package Strings;

public class removevowels {
    public static void main(String[] args) {

        String str = "Hello World";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if not a vowel
            if (!(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')) {
                result += ch;
            }
        }

        System.out.println("After removing vowels: " + result);
    }
}
