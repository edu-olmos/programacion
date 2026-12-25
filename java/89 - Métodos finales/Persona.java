public class Persona {
    protected String nombre;
    protected int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void imprimirDatosPersonales() {
        System.out.println("Nombre:" + nombre);
        System.out.println("Edad:" + edad);
    }

    public final boolean esMayor() {
        if (edad >= 18)
            return true;
        else
            return false;
    }
}
