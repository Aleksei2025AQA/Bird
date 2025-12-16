public class Main {
    public static void main(String[] args) {
        Bird[] birds = {
                new Sparrow(),
                new Sparrow(),
                new Cuckoo(),
                new Cuckoo(),
                new Parrot("Привет"),
                new Parrot("Java")
        };

        makeBirdsSing(birds);
    }

    public static void makeBirdsSing(Bird[] birds) {
        for (Bird bird : birds) {
            bird.sing();
        }
    }
}