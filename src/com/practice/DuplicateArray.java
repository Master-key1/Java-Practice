package com.practice;

import java.util.ArrayList;

public class DuplicateArray {
	public static void main(String[] args) {
		
		int num[] = new int[] {2, 3, 1, 2, 3};
	  
	     ArrayList<Integer> list =   findDuplicateArrays(num);
	     for (Integer i : list) {
			System.out.print(" :"+ i);
		}
	}

	public static ArrayList<Integer> findDuplicateArrays(int[] arr) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list  = new ArrayList<>();
		   arr = 	SortingArray.sort(arr);
		for(int i=0 ; i<arr.length;i++ ) {
			for(int j =i+1;j<arr.length;j++) {
				
				if(arr[i]==arr[j]) {
					list.add(arr[j]);
				}
			}
		}
		return list ;
	}

}
