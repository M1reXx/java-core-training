package shape;

public class Main2 {
    static void main() {
        Circle circle = new Circle("circle", 1L);

        Rectangle react = new Rectangle("react", 2L, 3L);

        Shape[] shapes = {circle, react};

        System.out.println("Before 2X:");
        for (Shape shape : shapes) {
            shape.describe();
        }

        System.out.println("After 2X:");

        circle.scale(2);
        react.scale(2);

        for (Shape shape : shapes) {
            shape.describe();
        }
    }
}


