package com.demo.lambda;

/*
 * 🔢 Scenario 3: Lambda with Parameters and Return Value
 */
interface calci{
	public abstract int add(int a,int b);
}
public class LambdaEpression3 {
	public static void main(String[] args) {
		
		calci c = (x,y) -> x+y;
		System.out.println("Addition  is :"+c.add(10, 15));
		
	}

}
