package Exersice;

public class Ex1 {
    public static int treugposled(int n, int currentNum, int countInCurrent) {
        if (n == 0) {
            return 0;
        }

        System.out.print(currentNum + " ");

        n--;

        // Решаем, что делать дальше
        if (countInCurrent == currentNum) {
            return treugposled(n, currentNum + 1, 1);
        } else {
            return treugposled(n, currentNum, countInCurrent + 1);
        }
    }

    public static void main(String[] args) {
        int n = 10; //Выводим первые 10 членов
        treugposled(n, 1, 1);
    }
}
