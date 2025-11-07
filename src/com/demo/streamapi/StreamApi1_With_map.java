package com.demo.streamapi;

import java.util.Arrays;
import java.util.List;

public class StreamApi1_With_map {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(2,3,1,2,3,4,5,6,7,8);
		numbers.stream()
		.distinct()
		.map(n->n*100)
		.forEach(System.out::println);
	}

}
