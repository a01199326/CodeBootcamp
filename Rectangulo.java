public class Rectangulo extends Figura{
    double x;
    double y;

    public Rectangulo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public double getArea() {
        return x * y;
    }

    @Override
    public double getPerimetro() {
        return 2 * x + 2 * y;
    }
    
}
