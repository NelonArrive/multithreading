package dev.nelon.concurrency.synchronization;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
	private static final Lock counterLock = new ReentrantLock();
	private static Integer counter = 0;
	
	public static void main(String[] args) {
		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 1_000_000; i++) {
				incrementCounter();
			}
		});
		
		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 1_000_000; i++) {
				incrementCounter();
			}
		});
		
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
		
		System.out.println("Counter: " + counter);
	}
	
	
	private static void incrementCounter() {
		counterLock.lock();
		counter++;
		counterLock.unlock();
	}
}
