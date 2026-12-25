public final class Punto {
    private int x, y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    void imprimirCuadrante() {
        System.out.print("[" + x + "," + y + "] ");
        if (x > 0 && y > 0)
            System.out.println("Se encuentra en el primer cuadrante.");
        else if (x < 0 && y > 0)
            System.out.println("Se encuentra en el segundo cuadrante.");
        else if (x < 0 && y < 0)
            System.out.println("Se encuentra en el tercer cuadrante.");
        else if (x > 0 && y < 0)
            System.out.println("Se encuentra en el cuarto cuadrante.");
        else
            System.out.println("El punto no está en un cuadrante.");
    }

    public static void main(String[] ar) {
        Punto punto1;
        punto1 = new Punto(4, 5);
        punto1.imprimirCuadrante();
        Punto punto2;
        punto2 = new Punto(-4, 5);
        punto2.imprimirCuadrante();

    }
}