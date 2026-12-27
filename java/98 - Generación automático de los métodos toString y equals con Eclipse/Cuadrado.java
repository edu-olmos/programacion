
/*Desarrollar una clase que represente un Cuadrado que tenga como atributo su lado y los siguientes métodos: constructor, getLado, setLado, toString, equals y hashCode.
    Utilizar las herramientas de Eclipse para generarlos.
*/
public class Cuadrado {
    private int lado;

    public Cuadrado(int lado) {
        super();
        this.lado = lado;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    @Override
    public String toString() {
        return "Cuadrado [lado=" + lado + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + lado;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cuadrado other = (Cuadrado) obj;
        if (lado != other.lado)
            return false;
        return true;
    }

}
