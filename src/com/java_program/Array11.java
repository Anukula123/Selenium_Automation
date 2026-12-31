/*Given an array of ints, return a new array length 2 containing the first and
last elements from the original array. The original array will be length 1 or
more.
makeEnds([1, 2, 3]) ? [1, 3]
makeEnds([1, 2, 3, 4]) ? [1, 4]
makeEnds([7, 4, 6, 2]) ? [7, 2]
public int[] makeEnds(int[] nums)
{
// write your logic here
}*/

package com.java_program;

import java.util.Arrays;

public class Array11 {
	public int[] makeEnds(int[] nums)
	{
		 return new int[] {nums[0], nums[nums.length - 1]};
	}
	public static void main(String[] args) {
		int nums[] = {1, 2, 3, 4};

        Array11 obj = new Array11();

        int result[] = obj.makeEnds(nums);

        System.out.println(Arrays.toString(result));
		
		
	}

}
