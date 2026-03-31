package Array;

import java.util.Arrays;

public class removeduplicate {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 2, 3, 4, 4, 5 };

        Arrays.sort(arr); // ensure sorted

        int j = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[j]) {
                j++;
                arr[j] = arr[i];
            }
        }

        // print unique elements
        System.out.print("After removing duplicates: ");
        for (int i = 0; i <= j; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}