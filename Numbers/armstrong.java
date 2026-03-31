package Numbers;

public class armstrong {
    public class Main {
        public static void main(String[] args) {

            int num = 153;
            int original = num;

            int digits = 0;
            int temp = num;

            // count digits
            while (temp > 0) {
                digits++;
                temp /= 10;
            }

            int sum = 0;
            temp = num;

            // calculate sum of powers
            while (temp > 0) {
                int digit = temp % 10;
                sum += Math.pow(digit, digits);
                temp /= 10;
            }

            if (sum == original) {
                System.out.println("Armstrong Number");
            } else {
                System.out.println("Not Armstrong");
            }
        }
    }
}
