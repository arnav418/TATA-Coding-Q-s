package Array;

import java.util.HashMap;

public class frequencynum {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 2, 3, 1, 4, 2 };

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            if (map.containsKey(num)) {
                map.put(num, map.get(num) + 1);
            } else {
                map.put(num, 1);
            }
        }

        // Print frequency
        for (int key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }
    }
}
