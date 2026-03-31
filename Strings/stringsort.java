package Strings;

import java.util.Arrays;

public class stringsort {

    public static void main(String[] args) {

        String str = "dcba";

        // convert string to char array
        char[] arr = str.toCharArray();

        // sort array
        Arrays.sort(arr);

        // convert back to string
        String sorted = new String(arr);

        System.out.println("Sorted string: " + sorted);
    }
}
