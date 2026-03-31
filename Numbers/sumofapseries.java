package Numbers;

public class sumofapseries {
    public static void main(String[] args) {

        int a = 2; // first term
        int d = 2; // common difference
        int n = 5; // number of terms

        int sum = n * (2 * a + (n - 1) * d) / 2;

        System.out.println("Sum of AP: " + sum);
    }
}
