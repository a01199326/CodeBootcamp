

public class Main {
    public static void main(String args[]) {
        Alumno alumno = new Alumno("Juno", 19, "A1234", "Hombre");
        Alumno alumno1 = new Alumno("Carlos", 18, "A1235", "Hombre");
        alumno.setGrupo("CarreraIRS");
        System.out.println(alumno.getGrupo());
        System.out.println(alumno1.getGrupo());
        double val = 5 / 5 - 3; //(5 / 5) - 3
        double val1 = Math.pow(5, 2); // 5^2
        double pi = Math.PI; // 3.141592653589....
        double tau = pi * 2;
        Circulo circulo = new Circulo(5);
        System.out.println(circulo.getArea());
        System.out.println(circulo.getPerimetro());
        System.out.println(circulo.getRadio());
        System.out.println(circulo.getDiametro());
        Figura figuras[] = {new Circulo(5), new Rectangulo(4, 4)};

        for (Figura figura: figuras) {
            System.out.println(figura.getArea());
        }
        // Cuadrado, Triangulo, Rombo, Hexagono
    }
}




