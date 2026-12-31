/*Given an array of ints, return true if the array is length 1 or more, and the
first element and the last element are equal.
sameFirstLast([1, 2, 3]) ? false
sameFirstLast([1, 2, 3, 1]) ? true
sameFirstLast([1, 2, 1]) ? true
public boolean sameFirstLast(int[] nums)
{
//write your logic here
}*/

package com.java_program;

public class Array4 {
	
    public static boolean sameFirstLast(int[] nums)
    {
        if(nums.length >= 1)
        {
            if(nums[0] == nums[nums.length - 1])
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            return false;
        }
    }

    public static void main(String[] args)
    {
        int[] a = {1, 2, 3};
    
        System.out.println(sameFirstLast(a));
       
    }
}
