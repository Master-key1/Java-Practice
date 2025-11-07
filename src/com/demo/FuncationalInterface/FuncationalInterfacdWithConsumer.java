package com.demo.FuncationalInterface;

import java.util.function.Consumer;

public class FuncationalInterfacdWithConsumer {
	
	public static void main(String[] args) {
		
		Consumer<Integer> val =  input -> {
			
			for(int i=0; i<input ;i++) {
		System.out.println("This is  index is "+i);
			}
		};
		
		val.accept(20);
	}

}
