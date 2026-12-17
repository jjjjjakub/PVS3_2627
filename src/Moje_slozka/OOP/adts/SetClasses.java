package Moje_slozka.OOP.adts;

import java.util.Objects;

public class SetClasses {
    public static void main(String[] args) {
        Coordinates c1 = new Coordinates(5,5);
        Coordinates c2 = new Coordinates(5,5);
        Coordinates c3 = new Coordinates(5,5);
        Coordinates c4 = new Coordinates(5,5);
        Coordinates c5 = new Coordinates(5,5);

    }
}

class Coordinates {
    int x,y;

    public Coordinates(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Coordinates{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Coordinates)) {
            return false;
        }

        Coordinates toCompare = (Coordinates) obj;
        return this.x == toCompare.x && this.y == toCompare.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x,y);
    }
}
