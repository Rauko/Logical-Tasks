package Block1Arrays;
/*
An array of integers is given.
Move all even numbers to the beginning and odd numbers to the end.

It's not necessary to maintain order.
This can be done in one pass.
*/

import java.util.Arrays;

public class Task2 {
    public static void numbers(){

        int[] array = {1, -3, 5, -1, 7, 8, -9, 1, 2, -5};
        System.out.println(Arrays.toString(array));

        int left = 0;
        int right = array.length-1;

        while (left < right) {
            while(left < right && array[left]%2==0){
                left++;
            }

            while(left < right && array[right]%2!=0){
                right--;
            }

            if(left < right){
                int temp = array[left];
                array[left] = array[right];
                array[right] = temp;
            }
        }
        System.out.println(Arrays.toString(array));
    }
}
