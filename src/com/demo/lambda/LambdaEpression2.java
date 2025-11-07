package com.demo.lambda;

/*
 * Scenario 2: Lambda with No Parameters
 */

interface greet2{
	public abstract void  sayHello();
}

public class LambdaEpression2{
	
	public static void main(String[] args) {
		
		greet2 g= ()-> System.out.println("Hello Nitesh.....");
		g.sayHello();
	}

}
