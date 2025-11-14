// SubArray Sum

import java.util.Arrays;

public class KandanesAlgorithm {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 10, 67};
        System.out.println("Arrays: " + Arrays.toString(arr));
        System.out.println(subArraySum(arr));
    }

    static int subArraySum(int[] arr){
        int currSum = arr[0];
        int maxSum = arr[0];

        for(int i = 1; i < arr.length; i++){
            currSum = Math.max(arr[i], currSum + arr[i]);
            maxSum = Math.max(maxSum, currSum);
        }
        return maxSum;
    }
}