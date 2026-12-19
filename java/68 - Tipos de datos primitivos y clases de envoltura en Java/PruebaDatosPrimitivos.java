/*
Imprimir los valores máximos y mínimos que pueden almacenar cada tipo de dato primitivo numéricos. Emplear las clases de envoltura para recuperar dichos valores.
*/

public class PruebaDatosPrimitivos {

    public static void main(String[] args) {
        System.out.println("Máximo y mínimo valor para un tipo de dato byte:");
        System.out.println(Byte.MIN_VALUE + " " + Byte.MAX_VALUE);
        System.out.println("Máximo y mínimo valor para un tipo de dato short:");
        System.out.println(Short.MIN_VALUE + " " + Short.MAX_VALUE);
        System.out.println("Máximo y mínimo valor para un tipo de dato int:");
        System.out.println(Integer.MIN_VALUE + " " + Integer.MAX_VALUE);
        System.out.println("Máximo y mínimo valor para un tipo de dato long:");
        System.out.println(Long.MIN_VALUE + " " + Long.MAX_VALUE);
        System.out.println("Máximo y mínimo valor para un tipo de dato float:");
        System.out.println(Float.MIN_VALUE + " " + Float.MAX_VALUE);
        System.out.println("Máximo y mínimo valor para un tipo de dato double:");
        System.out.println(Double.MIN_VALUE + " " + Double.MAX_VALUE);
    }
}

/*

Caracter de subrayado para mejorar la legibilidad del código.

En Java podemos utilizar el caracter '_' para separar bloques de números cuando inicializamos variables enteras y reales:

    public static void main(String[] args) {
        int premio=1_000_000;
        System.out.println("Premio mayor:"+premio);
    }
*/