package Recursion;

public class Reversenum {

    static int rev = 0;

    public static void main(String[] args) {
        int num = 1234;
        Rev(num);
        System.out.println(rev); // 4321
    }

    private static void Rev(int num) {
        if (num == 0) return;

        int lastd = num % 10;
        rev = rev * 10 + lastd;

        Rev(num / 10);
    }
}
