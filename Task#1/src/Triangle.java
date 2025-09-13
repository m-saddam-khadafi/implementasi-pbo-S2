public class Triangle extends Shape {
    private double a;
    private double t;

    public Triangle(double a, double t) {
        this.a = a;
        this.t = t;
    }
    // t

    @Override
    public double calculateArea() {
        return 0.5 * a * t;
    }
}
