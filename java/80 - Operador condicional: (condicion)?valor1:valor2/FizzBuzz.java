/*
Codificar un programa que muestre en pantalla los números del 1 al 100, sustituyendo los múltiplos de 3 por el palabra "Fizz" y, a su vez, los múltiplos de 5 por "Buzz". Para los números que, al mismo tiempo, son múltiplos de 3 y 5, mostrar el mensaje "FizzBuzz".
*/

public class FizzBuzz {
    public static void main(String[] ar) {
        for (int f = 1; f <= 100; f++)
            System.out.println(f % 3 == 0 && f % 5 == 0 ? "FizzBuzz" : (f % 3 == 0 ? "Fizz" : (f % 5 == 0 ? "Buzz" : f)));
    }
}

/*
public class FizzBuzz {
    public static void main(String[] ar) {
        for (int f = 1; f <= 100; f++)
            if (f % 3 == 0 && f % 5 == 0)
                System.out.println("FizzBuzz");
            else 
                if (f % 3 == 0)
                    System.out.println("Fizz");
                else 
                    if (f % 5 == 0)
                        System.out.println("Buzz");
                    else
                        System.out.println(f);
    }
}

*/