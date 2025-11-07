package com.practice;

public class MissingNum {
	public static void main(String[] args) {
		System.out.println("\nMissing Number : " + MissingNum.missingNum());
	}

	 public static int missingNum() {
		 int arr[] = new int[] {6 ,5, 8, 7, 1 ,4, 1, 3, 2};
			// code here
		 arr =       RemoveDuplicateElement.removeDuplicateArrays(arr);
		 for (Integer i : arr) {
				System.out.print(" :"+ i);
			}
		 System.out.println();
		 arr = SortingArray.sort(arr);
		 
		 for (Integer i : arr) {
				System.out.print(" :"+ i);
			}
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

}
