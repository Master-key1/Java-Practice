package com.demo.FuncationalInterface;

import java.util.Random;
import java.util.function.Supplier;

public class FuncationalInterfacdWithSupplier {

	public static void main(String[] args) {
		Supplier<Integer> randomNumber = ()-> new Random().nextInt(1000000);
		
		System.out.println(randomNumber.get());
	}
}
