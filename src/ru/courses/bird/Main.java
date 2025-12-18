package ru.courses.bird;

public class Main {
    public static void main(String[] args) {
        Bird sparrow = new Sparrow();
        Bird cuckoo = new Cuckoo();
        Bird parrot = new Parrot("Привет");

        sparrow.sing();
        cuckoo.sing();
        parrot.sing();
    }
}