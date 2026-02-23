package session10_bai03;

public class Main {
    public static void main(String[] args) {
        Duck duck = new Duck("Donald");
        Fish fish = new Fish("Nemo");

        System.out.println("==== CON VIT ====");
        duck.swim();
        duck.fly();

        System.out.println("==== CON CA ====");
        fish.swim();
    }
}
