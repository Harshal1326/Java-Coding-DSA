package Practice;

import java.util.Arrays;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {12, 34, 1,78, 56, 90};
        System.out.println(Arrays.toString(arr));

        int max = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > max){
                second = max;
                max = num;
            }
            else if(num < second && num != max){
                second = num; 
            }
        }
        System.out.println(second);
    }
}
