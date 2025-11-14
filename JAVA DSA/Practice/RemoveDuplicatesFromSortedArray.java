package Practice;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 6, 7, 7 ,8};
        System.out.println(Arrays.toString(arr));

        int i = 0;
        for(int j = 1; j < arr.length; j++){
            if(arr[i] != arr[j]){
                i++;
                arr[i] = arr[j];
            }
        }
        // return i + 1;
        int[] unique = Arrays.copyOfRange(arr, 0, i + 1);
        System.out.println(Arrays.toString(unique));
    }
}
