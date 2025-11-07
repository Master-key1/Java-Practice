package com.demo.lambda;

import java.util.Arrays;
import java.util.List;

/*
 * Scenario 5: Using Lambda with Collection forEach()
 */
public class LamdaEpression5 {
	
	public static void main(String[] args) {
		
        List<String> list = Arrays.asList("Java", "Spring", "Aurus");

        list.forEach(e-> System.out.println(e));
        
        list.forEach(e->{
        	System.out.println(e);
        	System.out.println(e);
        	System.out.println(e);
        });
        
	}

}
