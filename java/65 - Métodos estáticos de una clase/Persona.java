/*
Declarar una clase Persona con los atributos nombre y edad. Definir un método estático que reciba como parámetros dos objetos de la clase Persona y me retorne la que tiene una edad mayor, si son iguales retorne cualquiera de las dos.
*/

public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void imprimir() {
        System.out.println(this.nombre + " " + this.edad);
    }

    public static Persona mayor(Persona per1, Persona per2) {
        if (per1.edad >= per2.edad)
            return per1;
        else
            return per2;
    }

}