package Strings;

public class sumofnuminstring {
    public static void main(String[] args) {
        String str = "ab12cd34";
        int sum = 0;
        int num = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            } else {
                sum += num;
                num = 0;
            }
        }

        sum += num; // add last number

        System.out.println("Sum: " + sum);
    }
}
