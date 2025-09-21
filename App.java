public class App {
    public static void main(String[] args) {
        // Create Square
        Square square = new Square("Square", 4, 3);
        System.out.println(square.info());
        square.render();

        square.scale(2);
        System.out.println("After scaling:");
        System.out.println(square.info());
        square.render();

        // Create Circle
        Circle circle = new Circle("Circle", 5);
        System.out.println(circle.info());

        circle.scale(1.5);
        System.out.println("After scaling:");
        System.out.println(circle.info());
    }
}