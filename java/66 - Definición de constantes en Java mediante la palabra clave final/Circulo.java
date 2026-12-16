/*
Implementar una clase llamada Circulo. Definir una constante donde se debe almacenar el valor de PI (relación entre la longitud de una circunferencia y su diámetro). Además definir otro atributo donde almacenar el radio del círculo.
Al constructor debe llegar el radio y otro método debe retornar el perímetro.
*/

public class Circulo {
    private final double PI = 3.14159265358979323846;
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double retornarPerimetro() {
        return 2 * PI * radio;
    }

    public static void main(String[] ar) {
        Circulo circulo1 = new Circulo(5);
        System.out.println(circulo1.retornarPerimetro());
    }
}