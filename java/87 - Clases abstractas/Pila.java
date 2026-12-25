public class Pila extends Lista {

    public void insertar(int x) {
        Nodo nuevo = new Nodo();
        nuevo.info = x;
        nuevo.sig = raiz;
        raiz = nuevo;
    }

    public int extraer(int x) {
        if (raiz == null)
            return Integer.MAX_VALUE;
        else {
            int valor = raiz.info;
            raiz = raiz.sig;
            return valor;
        }
    }

    public static void main(String[] args) {
        Pila pila1 = new Pila();
        pila1.insertar(20);
        pila1.insertar(5);
        pila1.insertar(600);
        pila1.imprimir();        
    }

}