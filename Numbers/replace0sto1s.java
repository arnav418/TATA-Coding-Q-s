package Numbers;

public class replace0sto1s {
    public static void main(String[] args) {

        int num = 1020;

        String str = Integer.toString(num);
        str = str.replace('0', '1');

        int result = Integer.parseInt(str);

        System.out.println("Result: " + result);
    }
}
