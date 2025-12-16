package Exersice;

public class Ex2 {
    public static int printFrom1ToN(int n) {
        if (n == 0) {
            return 0;
        }

        printFrom1ToN(n - 1);
        System.out.print(n + " ");
        return 0;
    }

    public static void main(String[] args) {
        int n = 5;
        printFrom1ToN(n);
    }
}