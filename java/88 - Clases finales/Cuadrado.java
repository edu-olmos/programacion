/*
Desarrollar una clase que represente un Cuadrado. Definir dos métodos que retornen la superficie y el perímetro.
Crear la clase como 'final'.
*/

public final class Cuadrado {

    private int lado;

    public Cuadrado(int lado) {
        this.lado = lado;
    }

    public int retornarPerimetro() {
        return lado * 4;
    }

    public int retornarSuperficie() {
        return lado * lado;
    }

    public static void main(String[] ar) {
        Cuadrado cuadrado1 = new Cuadrado(20);
        System.out.println("El perímetro de un cuadrado de lado 20 es " +
                           cuadrado1.retornarPerimetro());
        System.out.println("La superficie de un cuadrado de lado 20 es " + 
                           cuadrado1.retornarSuperficie());
    }
}