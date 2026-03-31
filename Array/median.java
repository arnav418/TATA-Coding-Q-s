package Array;

public class median {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1 };
        java.util.Arrays.sort(arr);
        // will sort array in ascending order

        double median;
        int n = arr.length;

        if (n % 2 == 0) {
            median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
            // If even, average of two middle elements
        } else {
            median = arr[n / 2];
            // If odd, middle element is the median
        }

        System.out.println("Median: " + median);
    }
}
