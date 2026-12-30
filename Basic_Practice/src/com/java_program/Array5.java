/*Return an int array length 3 containing the first 3 digits of pi, {3, 1, 4}.
makePi() ? [3, 1, 4]
public int[] makePi()
{
// write your logic here
}*/


package com.java_program;

import java.util.Arrays;

public class Array5 {

    public int[] makePi()
    {
        int a[] = {3, 1, 4};

        return a;
    }

    public static void main(String[] args)
    {
        Array5 obj = new Array5();

        int[] result = obj.makePi();

        System.out.println(Arrays.toString(result));
    }
}
