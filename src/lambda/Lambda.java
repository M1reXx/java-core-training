package lambda;

public class Lambda {
    static void main() {
        System.out.println(calculate(21, 3, (a, b) -> a+b));
    }

    public static int calculate(int x, int y, Operation op) {
        return op.apply(x, y);
    }

}
