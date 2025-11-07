package com.demo.FuncationalInterface;

import java.util.function.Function;

public class FuncationalInterfaceWithFunction {

	
	public static void main(String[] args) {
		
		Function<Integer ,Double>  fun = rs -> {
			rs = rs * 85;
			return rs.doubleValue();
			};

		System.out.println(fun.apply(100));
		
	}
}
