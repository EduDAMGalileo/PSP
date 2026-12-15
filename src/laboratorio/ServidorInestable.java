package laboratorio;

public class ServidorInestable {

	private int fallosPendientes;

	public ServidorInestable(int fallos) {
		this.fallosPendientes = fallos;
	}

	public String consultar() {
		if (fallosPendientes > 0) {
			fallosPendientes--;
			throw new IllegalStateException("Servidor ocupado");
		}
		return "estado: OK";
	}
}
