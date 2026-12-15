package Moje_slozka.OOP.adts;

import java.util.ArrayList;
import java.util.Collections;

public class SetDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i <= 100; i++) {
            int randomNumber = (int) (Math.random() * 151);
            while (!numbers.contains(randomNumber)) {
                randomNumber = (int) (Math.random() * 151);
            }
        }

        Collections.sort(numbers);

        System.out.println(numbers);

    }
}
