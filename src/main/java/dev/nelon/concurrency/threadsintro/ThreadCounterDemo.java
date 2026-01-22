package dev.nelon.concurrency.threadsintro;

public class ThreadCounterDemo {
	public static void main(String[] args) {
		ThreadCounterWorker tcw1 = new ThreadCounterWorker("A", 15);
		ThreadCounterWorker tcw2 = new ThreadCounterWorker("B", 15);
		
		tcw1.start();
		tcw2.start();
	}
}
