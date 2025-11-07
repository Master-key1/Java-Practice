package com.practice;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicateElement {
	public static void main(String[] args) {
		
		int num[] = new int[] {6 ,5, 8, 7, 1 ,4, 1, 3, 2};
	  
			int[] list = removeDuplicateArrays(num);
	     for (Integer i : list) {
			System.out.print(" :"+ i);
		}
	}

	public static int [] removeDuplicateArrays(int[] arr) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list  = new ArrayList<>();
		//   arr = 	SortingArray.sort(arr);
		 
		for(int i=0 ; i<arr.length;i++ ) {
			int count= 0;
			for(int j =i+1;j<arr.length;j++) {
				
				if(arr[i]==arr[j]) {
					
					count++;
				}
			}
			if(count ==0) {
				list.add(arr[i]);
			}
		}
		int newList[] = new int[list.size()];
		int i=0;
		for(int x : list) {
			newList[i++]=x;
		}
		
		return newList ;
	}
}
