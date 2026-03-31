package Numbers;

//strong number is sum of factorial of digits = number itself
public class strong {
    public static void main(String[] args) {

        int num = 145;
        int original = num;

        int sum = 0;

        while (num > 0) {
            int digit = num % 10;

            // find factorial of digit
            int fact = 1;
            for (int i = 1; i <= digit; i++) {
                fact *= i;
            }

            sum += fact;
            num /= 10;
        }

        if (sum == original) {
            System.out.println("Strong Number");
        } else {
            System.out.println("Not Strong Number");
        }
    }
}
