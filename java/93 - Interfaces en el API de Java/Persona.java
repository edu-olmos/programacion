Declarar una clase 'Persona' y sus atributos 'nombre' y 'edad'. Implementar la interface 'Comparable' con tipo genérico.

Crear un ArrayList de tipo 'Persona' y ordenar las personas en forma alfabética.
Clase: Persona

public class Persona implements Comparable<Persona> {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    String retornarNombre() {
        return nombre;
    }

    int retornarEdad() {
        return edad;
    }

    public int compareTo(Persona o) {
        return nombre.compareTo(o.nombre);
    }
}
