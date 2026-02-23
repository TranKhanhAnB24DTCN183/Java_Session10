package session10_bai01;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        System.out.println("==== HINH TRON ====");
        System.out.println("Dien tich: " + circle.getArea());
        System.out.println("Chu vi: " + circle.getPerimeter());

        Shape rectangle = new Rectangle(4, 6);
        System.out.println("==== HINH CHU NHAT ====");
        System.out.println("Dien tich: " + rectangle.getArea());
        System.out.println("Chu vi: " + rectangle.getPerimeter());
    }
}
