package com.demo.lambda;

/*
 🧠 Scenario 1: Basic Lambda with a Functional Interface
 */


@FunctionalInterface
interface Greeting {
	void sayHello(String str);
}

public class LambdaEpression1 {

	public static void main(String[] args) {

		Greeting g = (val) -> {
			System.out.println("This is Greatting Msg ........");
			System.out.println("Hello " + val+" ................");
		};

		g.sayHello("Nitesh");

	}

}
