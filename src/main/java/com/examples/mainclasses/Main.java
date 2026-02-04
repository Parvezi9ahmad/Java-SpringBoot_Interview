package com.examples.mainclasses;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		Compute c = new Compute();
		Thread t1 = new Thread(() -> {
			for (int i = 0; i < 10000; i++) {
				c.counting();
			}
		});

		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 10000; i++) {
				c.counting();
			}
		});

		t1.start();
		t2.start();

		t1.join();
		t2.join();
		System.out.println("Counting value is : " + c.count);

	}

}
