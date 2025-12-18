package ru.courses.bird;

public class BirdDemo {
    public void demonstrate() {
        Bird sparrow = new Sparrow();
        Bird cuckoo = new Cuckoo();
        Bird parrot = new Parrot("Привет");

        sparrow.sing();
        cuckoo.sing();
        parrot.sing();
    }
}