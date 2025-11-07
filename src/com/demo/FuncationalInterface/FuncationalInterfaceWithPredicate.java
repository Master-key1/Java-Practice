package com.demo.FuncationalInterface;

import java.util.function.Predicate;

/*
 * Scenario 6: Filtering a List with Lambdas (Stream + Filter)
 */



public class FuncationalInterfaceWithPredicate {
	
	public static void main(String[] args) {
		Predicate<Integer> val = n -> n %2 ==0 ;
		System.out.println(val.test(10));
	}
	

}
