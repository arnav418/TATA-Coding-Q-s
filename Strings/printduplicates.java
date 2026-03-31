package Strings;

public class printduplicates {
    public static void main(String[] args) {

        String str = "programming";

        System.out.print("Duplicates: ");

        for (int i = 0; i < str.length(); i++) {

            boolean alreadyPrinted = false;

            // check if already processed
            for (int k = 0; k < i; k++) {
                if (str.charAt(i) == str.charAt(k)) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted)
                continue;

            int count = 1;

            // count occurrences
            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count > 1) {
                System.out.print(str.charAt(i) + " ");
            }
        }
    }
}
