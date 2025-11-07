package com.demo.streamapi;

import java.util.Arrays;
import java.util.List;

public class StreamApi1_With_Filter {
	
	public static void main(String[] args) {
		
		  List<String> names = Arrays.asList("Nitesh", "Rahul", "Sneha", "Neha", "Karan","Nikhil");
		  
		  System.out.println("Name starting with 'N' :");
		  names.stream()
		  .filter(name-> name.startsWith("N"))
		  .forEach(System.out::println);
  
		  System.out.println("\nName contains 'a' :" );
		  names.stream()
		  	.filter(n ->  n.contains("a"))
		  	.forEach(System.out::println);
	}

}
