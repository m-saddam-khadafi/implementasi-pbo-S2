//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape myCircle = new Circle(10.0);
        Shape mySquare = new Square(7.0);
        Shape myTriangle = new Triangle(20.0, 16.0);

        System.out.println("-------Circle--------");
        System.out.println("Luas Lingkaran : " + myCircle.calculateArea());
        System.out.println("Warna : " + myCircle.getColor());
        System.out.println("---------------------");

        System.out.println("-------Square--------");
        System.out.println("Luas Persegi : " + mySquare.calculateArea());
        System.out.println("Warna : " + mySquare.getColor());
        System.out.println("---------------------");

        System.out.println("------Triangle-------");
        System.out.println("Luas Segitiga : " + myTriangle.calculateArea());
        System.out.println("Warna : " + myTriangle.getColor());
        System.out.println("---------------------");
    }
}