/*
Implementación de un método recursivo que reciba un parámetro de tipo entero y luego llame en forma recursiva con el valor del parámetro menos 1.
*/

public class Recursividad {

    void imprimir(int x) {
        System.out.println(x);
        imprimir(x-1);
    }
    
    public static void main(String[] ar) {
        Recursividad re=new Recursividad();
        re.imprimir(5);
    }
}