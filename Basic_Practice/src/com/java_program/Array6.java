/*Given 2 arrays of ints, a and b, return true if they have the same first
element or they have the same last element. Both arrays will be length 1 or
more.
commonEnd([1, 2, 3], [7, 3]) ? true
commonEnd([1, 2, 3], [7, 3, 2]) ? false
commonEnd([1, 2, 3], [1, 3]) ? true
public boolean commonEnd(int[] a, int[] b)
{
// write your logic here
}*/

package com.java_program;

public class Array6 {
	
	public boolean commonEnd(int[] a, int[] b)
	{
	if(a[0] == b[0] || a[a.length-1] == b[b.length-1])
	        {
	            return true;
	        }
	        else
	        {
	            return false;
	        }
	}

	public static void main(String[] args) {
		  Array6 obj1 = new Array6();

	        int[] a = {1, 2, 3};
	        int[] b = {7, 3, 2};

	        System.out.println(obj1.commonEnd(a, b));

	}

}
