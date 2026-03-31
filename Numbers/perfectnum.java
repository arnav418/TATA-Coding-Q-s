package Numbers;

//6 → divisors: 1, 2, 3
// 👉 1 + 2 + 3 = 6 ✔ (Perfect)
// 28 → 1 + 2 + 4 + 7 + 14 = 28 ✔
// 10 → 1 + 2 + 5 = 8

public class perfectnum {
    public class Main {
        public static void main(String[] args) {

            int num = 28;
            int sum = 0;

            // find divisors
            for (int i = 1; i < num; i++) {
                if (num % i == 0) {
                    sum += i;
                }
            }

            if (sum == num) {
                System.out.println("Perfect Number");
            } else {
                System.out.println("Not Perfect Number");
            }
        }
    }

}
