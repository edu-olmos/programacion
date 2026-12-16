/*
Se desea almacenar los sueldos de operarios. Cuando se ejecuta el programa se debe pedir la cantidad de sueldos a ingresar. Luego crear un arreglo con dicho tamaño.
Imprimir todos los sueldos ingresados y mostrar el mayor de ellos.
*/

import java.util.Scanner;

public class PruebaMatriz1 {
    private Scanner teclado;
    private int[][] mat;

    public PruebaMatriz1() {
        teclado = new Scanner(System.in);
        System.out.print("Cuantas fila tiene la matriz:");
        int filas = teclado.nextInt();
        System.out.print("Cuantas columnas tiene la matriz:");
        int columnas = teclado.nextInt();
        mat = new int[filas][columnas];
        for (int f = 0; f < mat.length; f++) {
            for (int c = 0; c < mat[f].length; c++) {
                System.out.print("Ingrese componente:");
                mat[f][c] = teclado.nextInt();
            }
        }
    }

    public void imprimir() {
        for (int[] fila : mat) {
            for (int elemento : fila)
                System.out.print(elemento + " ");
            System.out.println();
        }
    }

    public static void main(String[] ar) {
        PruebaMatriz1 pm = new PruebaMatriz1();
        pm.imprimir();
    }
}