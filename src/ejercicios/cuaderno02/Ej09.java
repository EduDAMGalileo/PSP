package ejercicios.cuaderno02;

public class Ej09 {
	public static void main(String[] args) throws InterruptedException {
		Thread dormilon = new Thread(() -> {
			try {
				System.out.println("  dormilón: me echo una siesta de 10 s");
				Thread.sleep(10_000);
				System.out.println("  dormilón: he dormido entero");
			} catch (InterruptedException e) {
				System.out.println("  dormilón: ¡me interrumpen! Recojo y salgo");
			}
		}, "dormilon");

		dormilon.start();
		Thread.sleep(1000);
		System.out.println("main: pido al dormilón que pare");
		dormilon.interrupt();
		dormilon.join();
		System.out.println("main: el dormilón ha terminado");
	}
}
