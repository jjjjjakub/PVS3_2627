package Moje_slozka.OOP.adts.Generics;

public class GenericLink<T> {

    T data;
    GenericLink<T> next;

    void printLink() {
        GenericLink<T> curr = this;
        while (curr.next != null) {
            System.out.printf("|data: %s| ->", curr.data.toString());
            curr = curr.next;
        }

    }

    public class MyQueue {

        GenericLink<T> first, last;

        void enqueue(T toAdd) {
            GenericLink<T> link = new GenericLink<>();
            link.data = toAdd;

            if (isEmpty()) {
                first = link;
            } else {
                last.next = link;
            }
            last = link;

        }

        T dequeue() {
            if (isEmpty()){
                return null;
            }

            T toReturn = first.data;
            first = first.next;
            return toReturn;
        }

        T peek() {
            if (isEmpty()) {
                return null;
            }
            else {
                return first.data;
            }
        }

        int getSize() {
            int sizeCounter = 1;
            GenericLink<T> helper = first;

            if (isEmpty()) {
                return 0;
            }
            while (helper.next != null) {
                sizeCounter++;
                helper = helper.next;
            }
            return sizeCounter;
        }

        boolean isEmpty() {
            return first == null;
        }



    }


}