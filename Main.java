public class Main {
	public static void main(String[] args) {
		Counter counterTask = new Counter();

		Thread thread1 = new Thread(counterTask, "Thread-1");
		Thread thread2 = new Thread(counterTask, "Thread-2");
		Thread thread3 = new Thread(counterTask, "Thread-3");

		thread1.start();
		thread2.start();
		thread3.start();

		// Attesa della terminazione dei thread
		try {
			thread1.join();
			thread2.join();
			thread3.join();
		} catch (InterruptedException e) { System.out.println("Errore durante l'esecuzione dei thread: " + e.getMessage()); }

		// Test dell'applicazione ed analisi del risultato
		System.out.println("Conteggio finale atteso: 300000");
		System.out.println("Conteggio finale effettivo: " + counterTask.getCount());
	}
}