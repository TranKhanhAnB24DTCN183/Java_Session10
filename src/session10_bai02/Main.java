package session10_bai02;

public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota");
        Vehicle bicycle = new Bicycle("Giant");

        System.out.println("==== XE OTO ====");
        car.move();

        System.out.println("==== XE DAP ====");
        bicycle.move();
    }
}
