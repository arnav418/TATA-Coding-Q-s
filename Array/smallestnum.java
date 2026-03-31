package Array;

public class smallestnum {
    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7 };

        int min = arr[0]; // assume first element is smallest

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; // update min if smaller found
            }
        }

        System.out.println("Smallest number: " + min);
    }
}