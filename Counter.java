public class Counter implements Runnable {
	private int count = 0;

	@Override
	public void run() {
		int i = 0;
		
		// Il contatore viene incrementato almeno 100000 volte da ogni thread
		while (i < 100000) {
			synchronized (this) { count++; }
			i++;
		}
	}

	public int getCount() { return count; }
}