package com.demo.thread;


class MyRunnable implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		 for(int i =0 ; i<=5; i++) {
			 System.out.println(Thread.currentThread().getName() + " - running - : "+i);
		 }
	}
	
}
public class ThreadExample2 {
	public static void main(String[] args) {
		Thread t1 = new Thread( new MyRunnable(),"Thread-A");
		Thread t2 = new Thread( new MyRunnable(),"Thread-B");
		t1.start();
		t2.start();
		System.out.println("Main Thread is finished....!");
	}

}
/*
 * Main Thread is finished....!
Thread-B - running - : 0
Thread-B - running - : 1
Thread-B - running - : 2
Thread-A - running - : 0
Thread-A - running - : 1
Thread-A - running - : 2
Thread-A - running - : 3
Thread-A - running - : 4
Thread-B - running - : 3
Thread-B - running - : 4
Thread-A - running - : 5
Thread-B - running - : 5
*/

/*
 * Main Thread is finished....!
Thread-B - running - : 0
Thread-B - running - : 1
Thread-B - running - : 2
Thread-B - running - : 3
Thread-B - running - : 4
Thread-B - running - : 5
Thread-A - running - : 0
Thread-A - running - : 1
Thread-A - running - : 2
Thread-A - running - : 3
Thread-A - running - : 4
Thread-A - running - : 5

 
*/