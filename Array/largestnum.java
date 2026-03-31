package Array;

public class largestnum {

    public static void main(String[] args) {
        int[] arr = { 5, 2, 9, 1, 7 };

        int min = arr[0]; // assume first element is largest
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > min) {
                min = arr[i]; // update min if larger found
            }
        }
        System.out.println("Largest number: " + min);

    }

}
