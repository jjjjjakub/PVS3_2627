package Moje_slozka.OOP.adts.Generics;

public class Basics {

    static <T> void printArray(T[] arr) {
        for (T prvek : arr) {
            System.out.println(prvek.toString());
        }
    }

    static <E> E lastElement(E[] arr) {
        return arr[arr.length-1];
    }

    static <M extends Comparable<M>> M maxElement(M[] arr) {
        M max = arr[0];

        for (M prvek : arr) {
            if (max.compareTo(prvek) < 0) {
                max = prvek;
            }
        }

        return max;
    }


    public static void main(String[] args) {
        Double[] x = {5.5,4.4,3.3};
        String[] y = {"X","Y","C"};
        printArray(x);
        printArray(y);
        System.out.println(lastElement(x));
        System.out.println(lastElement(y));

        System.out.println("cig: " + maxElement(x));
    }
}
