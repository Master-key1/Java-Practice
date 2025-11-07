package com.demo.lambda;

import java.util.*;

public class OldSortExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Nitesh", "Kharose", "Aurus", "Pay");
        
        Collections.sort(names, new Comparator<String>() {
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        });

        System.out.println(names);
    }
}


 class LambdaSortExample {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Nitesh", "Kharose", "Aurus", "Pay");

		Collections.sort(names, (a, b) -> a.compareTo(b));

		System.out.println(names);
	}
}

