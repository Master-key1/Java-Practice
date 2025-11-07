package com.practice;

public class SecondLargestNumber {
	
	public static void main(String[] args) {
		System.out.println("Largest :" + 	SecondLargestNumber.getSecondLargest(new int[] {12, 35, 1, 10, 34, 1}));

		
	}
	 public static  int getSecondLargest(int[] arr) {
		 arr = SortingArray.sort(arr);
		 
		
	     int firstLarge =arr[arr.length-1];
	     int secondLarge =arr[arr.length-1];
	     
	     
		     for(int i=arr.length-1;i>0 ;i--) {
		    	 
		    	 for(int j= i-1 ;j>=0;j--) {
		    	if(firstLarge != arr[j]) {
		    	secondLarge = arr[j] ;
		    	return secondLarge;
		    	}
		    	}
		     }
	        return -1;
    }
   

}
