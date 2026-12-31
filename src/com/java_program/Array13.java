/*
Given an array of integers, return true if one of the first '4' elements in
the array is "9".
Hint: The array length may be less than '4'.
arr{10,20,3,9,5000}---> true
arr{10,20,3,85,5000}---> false
arr{10,20,3,50,9}---> fals
*/





package com.java_program;

public class Array13 {
	 public boolean arrayFront9(int[] nums) {

	        int limit = Math.min(4, nums.length);

	        for (int i = 0; i < limit; i++) {
	            if (nums[i] == 9) {
	                return true;
	            }
	        }

	        return false;
	    }

	
	
	public static void main(String[] args) {
		  int nums[] = {10, 20, 3, 9, 5000};

	        Array13 obj = new Array13();

	        System.out.println(obj.arrayFront9(nums));

	}

}
