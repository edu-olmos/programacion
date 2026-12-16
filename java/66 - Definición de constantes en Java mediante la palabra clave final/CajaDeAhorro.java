/*
Implementar una clase llamada CajaDeAhorro. Se debe almacenar el número de documento del titular y el monto depositado. Una vez que se carga el documento no permitir su cambio.
Plantear dos constructores uno que llegue el documento del titular y el monto a depositar, y un segundo constructor que solo llegue el documento
*/

public class CajaDeAhorro {
	private final String documento;
	private float monto;

	public CajaDeAhorro(String documento, float monto) {
		this.documento = documento;
		this.monto = monto;
	}

	public CajaDeAhorro(String documento) {
		this.documento = documento;
		this.monto = 0;
	}

	public void imprimir() {
		System.out.println("Documento:" + documento + "  Saldo:" + monto);
	}

	public static void main(String[] args) {
		CajaDeAhorro caja1 = new CajaDeAhorro("21222333", 1000);
		CajaDeAhorro caja2 = new CajaDeAhorro("36454444");
		caja1.imprimir();
		caja2.imprimir();
	}
}