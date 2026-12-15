package ejercicios.cuaderno02;

public class Ej10 {
	public static void main(String[] args) throws InterruptedException {
		Thread contador = new Thread(() -> {
			long n = 0;
			while (!Thread.currentThread().isInterrupted()) {
				n++;
			}
			System.out.println("  contador: me piden parar; he llegado a " + n);
		}, "contador");

		contador.start();
		Thread.sleep(500);
		contador.interrupt();
		contador.join();
		System.out.println("main: terminado");
	}
}
