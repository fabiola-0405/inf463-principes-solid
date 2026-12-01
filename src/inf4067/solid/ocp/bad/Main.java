package inf4067.solid.ocp.bad;

public class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        Rectangle rect = new Rectangle(5, 4);
        Circle circle = new Circle(3);
        System.out.println("Aire du rectangle (bad) : " + calculator.calculateArea(rect));
        System.out.println("Aire du cercle (bad) : " + calculator.calculateArea(circle));
    }
}
