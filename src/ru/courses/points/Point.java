package ru.courses.points;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Point {
    private List<Characteristic> characteristics = new ArrayList<>();

    public Point(Characteristic... characteristics) {
        this.characteristics.addAll(Arrays.asList(characteristics));
    }

    public void addCharacteristic(Characteristic c) {
        characteristics.add(c);
    }

    public Coordinate getCoordinate() {
        for (Characteristic c : characteristics)
            if (c instanceof Coordinate) return (Coordinate) c;
        return null;
    }

    public Color getColor() {
        for (Characteristic c : characteristics)
            if (c instanceof Color) return (Color) c;
        return null;
    }

    public Time getTime() {
        for (Characteristic c : characteristics)
            if (c instanceof Time) return (Time) c;
        return null;
    }
}