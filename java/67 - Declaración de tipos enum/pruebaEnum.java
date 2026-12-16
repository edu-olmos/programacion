public class PruebaEnum {
    public static void main(String[] ar) {
        Mes mes1 = Mes.AGOSTO;
        System.out.print(mes1 + " " + mes1.retornarNumero()); // AGOSTO 8
    }
}


/*
Si queremos mostrar todos los nombres de meses y el número de mes que corresponde podemos modificar el proyecto anterior:
*/

/*
public class PruebaEnum {

    public static void main(String[] ar) {
        for (Mes mes : Mes.values())
            System.out.println(mes + " " + mes.retornarNumero());
    }

}
*/