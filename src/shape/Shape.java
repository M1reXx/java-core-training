package shape;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double area();

    public void describe() {
        System.out.println(name + ", area: " + area());
    }
}

//Условие: Создайте абстрактный класс Shape с полем name, абстрактным методом area() (площадь) и обычным
//методом describe(), который выводит название фигуры и её площадь. Создайте интерфейс Scalable с методом
//scale(double factor), который увеличивает или уменьшает фигуру. Реализуйте классы Circle (круг) и Rectangle
//    (прямоугольник): они наследуют Shape и реализуют Scalable. В oop.main создайте массив Shape[], выведите описание
//        каждой фигуры, затем увеличьте все масштабируемые фигуры в 2 раза и выведите их снова.