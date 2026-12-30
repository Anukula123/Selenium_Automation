/*Given an array of ints length 3, figure out which is larger, the first or
last element in the array, and set all the other elements to be that value.
Return the changed array.
maxEnd3([1, 2, 3]) ? [3, 3, 3]
maxEnd3([11, 5, 9]) ? [11, 11, 11]
maxEnd3([2, 11, 20]) ? [20,20,20]
public int[] maxEnd3(int[] nums)
{
}
*/
package com.java_program;

import java.util.Arrays;

public class Array9 {
	
		public int[] maxEnd3(int[] nums)
		{
		   int max;
           if(nums[0] > nums[2])
		    {
		        max = nums[0];
		    }
		    else
		    {
		        max = nums[2];
		    }
            nums[0] = max;
		    nums[1] = max;
		    nums[2] = max;

		    return nums;
		}

	public static void main(String[] args) 
	{
		
		int arr[]= {2,11,20};
		Array9 obj= new Array9();
		System.out.println(Arrays.toString(obj.maxEnd3(arr)));

	}

}
