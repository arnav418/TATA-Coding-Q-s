package Strings;

public class removechar {
    public static void main(String[] args) {

        String str = "Hello@123 World!";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if alphabet
            if ((ch >= 'a' && ch <= 'z') ||
                    (ch >= 'A' && ch <= 'Z')) {
                result += ch;
            }
        }

        System.out.println("Result: " + result);
    }
}
