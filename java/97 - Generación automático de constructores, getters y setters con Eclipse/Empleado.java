
/*Confeccionar una clase que represente un empleado. Definir los campos nombre y sueldo.
    Crear dos constructores, uno que llegue el nombre y el sueldo y otro que solo llegue el nombre y se inicialice el sueldo en 1000. Crear getters y setters de los campos nombre y sueldo.
*/
public class Empleado {
    private String nombre;
    private float sueldo;

    public Empleado(String nombre, float sueldo) {
        super();
        this.nombre = nombre;
        this.sueldo = sueldo;
    }

    public Empleado(String nombre) {
        super();
        this.nombre = nombre;
        this.sueldo = 1000;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getSueldo() {
        return sueldo;
    }

    public void setSueldo(float sueldo) {
        this.sueldo = sueldo;
    }

}
