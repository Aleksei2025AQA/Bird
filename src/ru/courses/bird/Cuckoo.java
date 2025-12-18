package ru.courses.bird;

public class Cuckoo extends Bird {
    public void sing() {
        int count = (int)(Math.random() * 10) + 1;
        for (int i = 0; i < count; i++) {
            System.out.print("ку-ку");
            if (i < count - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}