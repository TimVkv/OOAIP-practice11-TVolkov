package Exersice;

public class Ex3 {
    public static int printFromAToB(int a, int b) {
        System.out.print(a + " ");
        if (a == b) {
            return 0;
        }

        if (a < b) {
            return printFromAToB(a + 1, b);
        } else {
            return printFromAToB(a - 1, b);
        }
    }

    public static void main(String[] args) {
        System.out.print("A<B (3 до 7): ");
        printFromAToB(3, 7);
        System.out.println();

        System.out.print("A>B (7 до 3): ");
        printFromAToB(7, 3);
    }
}