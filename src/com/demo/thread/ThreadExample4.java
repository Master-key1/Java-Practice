package com.demo.thread;

class MyThread3 extends Thread {

	public void run() {

		System.out.println(getName()+ " With priority "+getPriority());
		
	}
}

public class ThreadExample4 {

	public static void main(String[] args) {
		
		MyThread3 t1  =  new MyThread3();
		MyThread3  t2 = new MyThread3();
		MyThread3  t3 = new MyThread3();
		   System.out.println("Before start t1: " + t1.isAlive());
		   System.out.println("Before start t2: " + t2.isAlive());
		   System.out.println("Before startn t3: " + t3.isAlive());
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.NORM_PRIORITY);
		t3.setPriority(Thread.MAX_PRIORITY);
		
		
		t1.start();
		t1.setName("Thread-A");
		System.out.println();
		t2.start();
		t2.setName("Thread-B");
		System.out.println();
		t3.start();
		t3.setName("Thread-C");
		System.out.println();
		
		
		  System.out.println("After  start t1: " + t1.isAlive());
		   System.out.println("After  start t2: " + t2.isAlive());
		   System.out.println("After  start t3: " + t3.isAlive());
		   
		Thread t = Thread.currentThread(); // main thread
        System.out.println("Current thread: " + t.getName());
        System.out.println("Priority: " + t.getPriority());
	}
}
