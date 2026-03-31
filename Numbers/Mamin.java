package Numbers;

public class Mamin {
    public static void main(String[] args) {

        int num = 52734;

        int max = 0;
        int min = 9;

        while (num > 0) {
            int digit = num % 10; // extract last digit

            if (digit > max) {
                max = digit;
            }

            if (digit < min) {
                min = digit;
            }

            num = num / 10; // remove last digit
        }

        System.out.println("Maximum digit: " + max);
        System.out.println("Minimum digit: " + min);
    }
}
