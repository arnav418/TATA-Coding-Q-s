package Array;

import java.util.Arrays;

public class ascdesc {

    public static void main(String[] args) {

        int[] arr = { 5, 2, 9, 1 };

        Arrays.sort(arr);

        System.out.print("Ascending: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

/// import java.util.Arrays;

// public class Main {
// public static void main(String[] args) {

// int[] arr = {5, 2, 9, 1};

// Arrays.sort(arr); // first sort ascending

// System.out.print("Descending: ");
// for (int i = arr.length - 1; i >= 0; i--) {
// System.out.print(arr[i] + " ");
// }
// }
// }
