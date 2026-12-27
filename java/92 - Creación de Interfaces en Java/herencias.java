public interface Interface1 {
    void metido1();
}

public interface Interface2 extends Interface1 {
    void metodo2();
    void metodo3();
}


public class PruebaInterfaces implements Interface2 {

    public void metido1() {

    }

    public void metodo2() {

    }

    public void metodo3() {

    }

}

/*Herencia múltiple en interfaces */

public interface A {
    void metodo1();
}

public interface B {
    void metodo2();
}

public interface C extends A, B {
    void metodo3();
}


public class PruebaInterfaces implements C{

    public void metodo1() {
        
    }

    public void metodo2() {
        
    }

    public void metodo3() {
        
    }

}
