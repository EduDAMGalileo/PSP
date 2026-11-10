package hilos;

public class AppSuma {
	public static void main(String[] args) throws InterruptedException {
		Suma s = new Suma(3, 4);
		Thread t = new Thread(s);
		t.start();
		// imprescindible antes de leer
		t.join();                       
		System.out.println(s.getTotal());

	}

}
