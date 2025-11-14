// Merge the sorted arrays

import java.util.Arrays;

public class MergeSortArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 5, 7};
        int[] arr2 = {3, 4, 6, 8};
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));

        System.out.println(Arrays.toString(mergeArrays(arr1, arr2)));
    }

    static int[] mergeArrays(int[] arr1, int[] arr2){
        int n = arr1.length;
        int m = arr2.length;
        int[] result = new int[n + m]; 

        int i = 0, j = 0, k = 0;
        
        while(i < n && j < m){
            if(arr1[i] < arr2[j]){
                result[k++] = arr1[i++];
            } else{
                result[k++] = arr2[j++];
            }
        }
        while(i < n){
            result[k++] = arr1[i++];
        }
        while(j < m){
            result[k++] = arr2[j++];
        }
        return result;
    }
}
