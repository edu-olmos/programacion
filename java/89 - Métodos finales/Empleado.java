public class Empleado extends Persona {
    protected int sueldo;

    public Empleado(String nombre, int edad, int sueldo) {
        super(nombre, edad);
        this.sueldo = sueldo;
    }

    public void imprimirSueldo() {
        System.out.println("El sueldo es:" + sueldo);
    }
}