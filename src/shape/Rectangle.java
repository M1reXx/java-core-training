package shape;

public class Rectangle extends Shape implements Scalable {
    private double height;
    private double width;

    public Rectangle(String name, double height, double width) {
        super(name);
        this.height = height;
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public double area() {
        return height * width;
    }

    @Override
    public void scale(double factor) {
        setHeight(height * factor);
        setWidth(width * factor);
    }
}
