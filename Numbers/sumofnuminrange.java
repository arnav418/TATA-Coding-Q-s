package Numbers;

public class sumofnuminrange {
    public static void main(String[] args) {

        int start = 1;
        int end = 5;

        int sum = 0;

        for (int i = start; i <= end; i++) {
            sum += i;
        }

        System.out.println("Sum: " + sum);
    }
}
