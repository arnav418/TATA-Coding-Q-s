package Strings;

public class findwordwithmorerepeated {

    public static void main(String[] args) {

        String str = "apple banana mango";

        String[] words = str.split(" ");

        String result = "";
        int maxRepeat = 0;

        for (String word : words) {

            int[] freq = new int[256];

            // count characters
            for (int i = 0; i < word.length(); i++) {
                freq[word.charAt(i)]++;
            }

            // find max repetition in this word
            int currentMax = 0;
            for (int count : freq) {
                if (count > currentMax) {
                    currentMax = count;
                }
            }

            // compare with global max
            if (currentMax > maxRepeat) {
                maxRepeat = currentMax;
                result = word;
            }
        }

        System.out.println("Word with highest repetition: " + result);
    }
}
