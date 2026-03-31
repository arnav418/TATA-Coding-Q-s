package Array;

public class avgarray {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5 };

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            sum += num; // add each element to sum
        }

        double average = (double) sum / arr.length; // calculate average
        System.out.println("Average of array: " + average);

    }

}
