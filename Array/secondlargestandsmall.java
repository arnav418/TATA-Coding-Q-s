package Array;

public class secondlargestandsmall {
    public static void main(String[] args) {

        int[] arr = { 5, 2, 9, 1, 7 };

        // if (arr.length < 2) {
        // System.out.println("Not enough elements");
        // return;
        // }

        int smallest, secondSmallest;
        int largest, secondLargest;

        // Initialize using first two elements
        if (arr[0] < arr[1]) {
            smallest = arr[0];
            secondSmallest = arr[1];
        } else {
            smallest = arr[1];
            secondSmallest = arr[0];
        }

        if (arr[0] > arr[1]) {
            largest = arr[0];
            secondLargest = arr[1];
        } else {
            largest = arr[1];
            secondLargest = arr[0];
        }

        // Start loop from index 2
        for (int i = 2; i < arr.length; i++) {
            int num = arr[i];

            // Second Smallest logic
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num < secondSmallest && num != smallest) {
                secondSmallest = num;
            }

            // Second Largest logic
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        System.out.println("Second Smallest: " + secondSmallest);
        System.out.println("Second Largest: " + secondLargest);
    }
}