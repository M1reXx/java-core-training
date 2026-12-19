package shape;

public class Circle extends Shape implements Scalable{
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return 3.14 * (radius * radius);
    }

    @Override
    public void scale(double factor) {
        setRadius(radius * factor);
    }
}
