package Array;

public class searchelement {
    public static void main(String[] args) {

        int[] arr = { 5, 2, 9, 1, 7 };
        int key = 9;

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
