package Block1Arrays;
/*
An array of int numbers (positive and negative) is given.
Move the array of numbers to a new array of the same size,
placing all the negative numbers at the beginning of the
new array (the order of the numbers does not need to be
preserved). Solve in one iteration.
*/

import java.util.Arrays;

public class Task1alt {
    public static void numbers(){

        int[] array = {1, -3, 5, -1, 7, 8, -9, 1, 2, -5};
        System.out.println(Arrays.toString(array));

        int[] newArray = new int[array.length];

        int j = 0;
        int i = array.length-1;

        for (int k : array) {

            if (k < 0) {
                newArray[j] = k;
                j++;
            } else {
                newArray[i] = k;
                i--;
            }
        }

        System.out.println(Arrays.toString(newArray));
    }
}