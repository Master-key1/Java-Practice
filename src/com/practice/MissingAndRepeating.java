package com.practice;

import java.util.ArrayList;

public class MissingAndRepeating {
	public static void main(String[] args) {
		int [] num = new int[]{4, 3, 6, 2, 1, 1};
		System.out.println("Repeating :\n Missing Element :");
		for(Integer x :findTwoElement(num)){
			System.out.println(x);
		}
	}
    static ArrayList<Integer> findTwoElement(int arr[]) {
        // code here
         ArrayList<Integer> list = new  ArrayList<Integer>();
         list.add(findDuplicateArrays(arr));
        
        list.add(missingNum(arr));
        return list;
    }
   static int  findDuplicateArrays(int[] arr) {
		// TODO Auto-generated method stub
		
		 arr= sort(arr);
		for(int i=0 ; i<arr.length;i++ ) {
			for(int j =i+1;j<arr.length;j++) {
				
				if(arr[i]==arr[j]) {
					return (arr[j]);
				}
			}
		}
		return 0 ;
	}
	  static int missingNum(int [] arr) {
			// code here
		 arr = removeDuplicateArrays(arr);
		
		
		 arr = sort(arr);
		 
		
			int i = 0;
			int temp = 1;
			for (int y : arr) {

				if (temp != y) {
					return temp;
				}
				temp++;
			}
			return arr[arr.length-1]+1;
		}
		
	 static int[] sort(int[] arr) {
		int i = 0;
		int j = 0;
		for (i = 0; i < arr.length; i++) {
			for (j = i + 1; j < arr.length; j++) {

				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return arr;
	}
	public static int [] removeDuplicateArrays(int[] arr) {
			// TODO Auto-generated method stub
			ArrayList<Integer> list  = new ArrayList<>();
			 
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
