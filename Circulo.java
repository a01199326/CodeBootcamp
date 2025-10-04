public class Circulo extends Figura{
    
    private double radio;

    public Circulo(double radio){
        this.radio = radio;
    }


    public double getRadio(){
        return radio;
    }

    public double getDiametro() {
        return 2 * radio;
    }

    @Override
    public double getArea(){
        return Math.PI * (radio * radio);
    }
    @Override
    public double getPerimetro(){
        return Math.PI * diametro;
    }

}
