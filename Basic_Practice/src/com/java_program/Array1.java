
/*Given an int array length 3, if there is 2 in the array immediately followed
by a 3, change the element 3 to 0, and return the changed array.
123---120
234---204
122---122
int[] meth1()
{
//write your logic here
}-------------------------------------------
*/


package com.java_program;

public class Array1 {
	
	public static int[] meth1(int[] arr) {

        if (arr[0] == 2 && arr[1] == 3) 
        {
            arr[1] = 0;
        }

        if (arr[1] == 2 && arr[2] == 3)
        {
            arr[2] = 0;
        }

        return arr;
    }


	public static void main(String[] args) {
		int[] a = {1, 2, 3};

        int[] b = meth1(a);

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i]);
		
	}

}
}