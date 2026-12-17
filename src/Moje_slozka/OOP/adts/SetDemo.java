package Moje_slozka.OOP.adts;

import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
//        ArrayList<Integer> numbers = new ArrayList<>();
//        for (int i = 0; i <= 100; i++) {
//            int randomNumber = (int) (Math.random() * 151);
//            while (!numbers.contains(randomNumber)) {
//                randomNumber = (int) (Math.random() * 151);
//            }
//        }

//        Collections.sort(numbers);
//
//        System.out.println(numbers);
//        numbers.clear();


        Set<Integer> uniqueNumbers = new HashSet<>();
        List<Integer> uniqueList = new ArrayList<>(uniqueNumbers);

        while (uniqueNumbers.size() < 100) {
            uniqueNumbers.add((int)(Math.random()*151));
        }

        for (Integer number : uniqueList) {
            System.out.println(number);
        }

    }
}
