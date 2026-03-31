package Array;

public class sumofarray {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5 };

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            sum += num; // add each element to sum
        }

        System.out.println("Sum of array: " + sum);
    }
}
