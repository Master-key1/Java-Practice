package com.demo.thread;

class MyThread2 extends Thread {

	public void run() {

		for (int i = 0; i <= 5; i++) {
			System.out.println( Thread.currentThread().getName()+" -value -"+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}
}

public class ThreadExample3 {

	public static void main(String[] args) {
		
		MyThread2 t1  =  new MyThread2();
		MyThread2  t2 = new MyThread2();
		
		t1.start();
		t1.setName("Thread-A");
		try {
			t1.join();
		}catch (InterruptedException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		t2.start();
		t2.setName("Thread-B");
		System.out.println();
	}
}
