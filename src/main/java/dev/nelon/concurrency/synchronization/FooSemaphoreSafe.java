package dev.nelon.concurrency.synchronization;

import java.util.concurrent.Semaphore;

public class FooSemaphoreSafe {
	private final Semaphore betweenFirstAndSecond = new Semaphore(0);
	private final Semaphore betweenSecondAndThird = new Semaphore(0);
	
	public void first() {
		System.out.println("first");
		betweenFirstAndSecond.release();
	}
	
	public void second() {
		try {
			betweenFirstAndSecond.acquire();
			System.out.println("second");
			betweenSecondAndThird.release();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}
	
	public void third() {
		try {
			System.out.println("third");
			betweenSecondAndThird.acquire();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}
	
	
}
