package hilos;

class Suma implements Runnable {
	private final int a, b;
	private int total;

	Suma(int a, int b) { 
		this.a = a; 
		this.b = b; 
	}

	@Override
	public void run() { 
		total = a + b; 
	}

	int getTotal() { 
		return total; 
	}
}
