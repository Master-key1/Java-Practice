package com.demo.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApi1_With_map2 {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
		
	List<Integer> list = 	numbers.stream()
									.map(n-> n*n)
									.collect(Collectors.toList());
		
		System.out.println(list);
		
	List<Integer> nums = 	numbers.stream()
			   .map(n-> (n%2==0) ? n*n : n+1)
			   .collect(Collectors.toList());
	System.out.println(nums);
	}

}
