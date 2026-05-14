public class Counter implements Runnable {
	private int count = 0;

	@Override
	public synchronized void run() {
		int i = 0;
		
		// Il contatore viene incrementato almeno 100000 volte da ogni thread
		while (i < 100000) {
			count++;
			i++;
		}
	}

	public int getCount() { return count; }
}