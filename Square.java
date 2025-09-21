public class Square extends Shape implements Scalable, Renderable {
    private double length;
    private double width;

    public Square(String type, double length, double width) {
        super(type);
        this.length = length;
        this.width = width;
    }

    public double getLength() { return length; }
    public void setLength(double length) { this.length = length; }

    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }

    @Override
    public double area() {
        return length * width;
    }

    @Override
    public void scale(double factor) {
        length *= factor;
        width *= factor;
    }

    @Override
    public void render() {
        System.out.println("Rendering " + type + ": ...");
    }

    @Override
    public String toString() {
        return "Square(type=" + type + 
               ", length=" + length + 
               ", width=" + width + ")";
    }
}