/*
Given an array of ints length 3, return an array with the elements "rotated
left" so {1, 2, 3} yields {2, 3, 1}.
rotateLeft3([1, 2, 3]) ? [2, 3, 1]
rotateLeft3([5, 11, 9]) ? [11, 9, 5]
rotateLeft3([7, 0, 0]) ? [0, 0, 7]
public int[] rotateLeft3(int[] nums)
{
// write your logic here
}*/

package com.java_program;

import java.util.Arrays;

public class Array8 {
	public int[] rotateLeft3(int[] nums)
	{
		 int[] arr = {nums[1], nums[2], nums[0]};

	        return arr;
	}
	
	public static void main(String[] args) {
		 Array8 obj = new Array8();

	        int[] nums = {5, 11, 9};

	        int[] result = obj.rotateLeft3(nums);

	        System.out.println(Arrays.toString(result));
		
		

	}

}
