package Array;

public class addnewelement {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3 };

        int newElement = 4;

        // create new array with size +1
        int[] newArr = new int[arr.length + 1];

        // copy old elements
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }

        // add new element
        newArr[arr.length] = newElement;

        // print
        for (int num : newArr) {
            System.out.print(num + " ");
        }
    }
}
