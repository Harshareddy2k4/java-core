package com.collectionss;

class Loading extends Thread {
	@Override
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println("Loading.....");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		}
	}
}

class Waiting extends Thread {
	@Override
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println("Please wait.....");
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {

				e.printStackTrace();
			}
		}
	}
}

public class MultiThread1 {

	public static void main(String[] args) {
		Loading m = new Loading();
		Waiting w = new Waiting();
		m.start();
		w.start();

	}

}
