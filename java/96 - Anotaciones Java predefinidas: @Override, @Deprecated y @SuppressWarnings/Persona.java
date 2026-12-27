public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Deprecated
    public String retornarNombre() {
        return this.nombre;
    }

    public String getNombre() {
        return this.nombre;
    }

    public static void main(String[] ar) {
        Persona persona1 = new Persona("juan", 22);
        System.out.println(persona1.retornarNombre());
        System.out.println(persona1.getNombre());
    }
}

