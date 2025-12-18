package ru.courses.bird;

public class Parrot extends Bird {
    private String text;

    public Parrot(String text) {
        this.text = text;
    }

    public void sing() {
        int n = (int)(Math.random() * text.length()) + 1;
        System.out.println(text.substring(0, n));
    }
}
