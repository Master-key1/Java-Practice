package com.demo.lambda;

/*
 * 🔁 Scenario 4: Lambda with Multiple Statements
 */

interface calculator {
	public abstract int add(int x, int y);
}

public class LambdaEpression4 {

	public static void main(String[] args) {

			calculator c = (a,b)->{
				System.out.println("parameter 1 : "+a);
				System.out.println("parameter 2 : "+b);
				return a +b;
			};
			
		int resp = 	c.add(15, 2);
		System.out.println("Addition is : "+ resp);
	}
}
