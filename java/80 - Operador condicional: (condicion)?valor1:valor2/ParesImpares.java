/*
Mostrar los números del 1 al 100 e indicar si se trata de un número par o impar.
*/

public class ParesImpares {
    public static void main(String[] ar) {
        for (int f = 1; f <= 100; f++)
            System.out.println(f + " es " + (f % 2 == 0 ? "par" : "impar"));
    }
}