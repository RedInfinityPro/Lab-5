public abstract class Shape {
    protected String type;

    public Shape(String type) {
        this.type = type;
    }

    public String info() {
        return "Shape Type: " + type + 
               ", Perimeter: " + perimeter() + 
               ", Area: " + area();
    }

    public abstract double perimeter();
    public abstract double area();
}