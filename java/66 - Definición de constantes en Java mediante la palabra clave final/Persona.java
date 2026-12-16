/*
Plantear una clase Persona con los atributos nombre y edad. Implementar un método que retorne si es mayor de edad (almacenar en una constante estática el valor 18 que representa la mayoría de edad)
*/

public class Persona {
    private static final int MAYOREDAD = 18;
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void imprimir() {
        System.out.println(nombre + " " + edad);
    }

    public String retornarNombre() {
        return nombre;
    }

    public boolean esMayor() {
        if (edad >= MAYOREDAD)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        Persona persona1 = new Persona("Juan", 23);
        if (persona1.esMayor())
            System.out.println("Es mayor de edad " + persona1.retornarNombre());
        else
            System.out.println("No es mayor de edad " + persona1.retornarNombre());
    }
}