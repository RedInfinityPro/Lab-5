public class Circle extends Shape implements Scalable {
    private double radius;

    public Circle(String type, double radius) {
        super(type);
        this.radius = radius;
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle(type=" + type + 
               ", radius=" + radius + ")";
    }
}