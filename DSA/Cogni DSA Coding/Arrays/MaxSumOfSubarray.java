import java.util.Arrays;

public class MaxSumOfSubarray {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(Arrays.toString(arr));
        System.out.println("K value is: " + k);
        System.out.println(maxSum(arr, k));
    }

    static int maxSum(int[] arr, int k){
        int windowSum = 0, maxSum = 0;

        // First Window
        for(int i = 0; i < k; i++){
            windowSum += arr[i];
        }
        maxSum = windowSum;

        // Slide the window
        for(int i = k; i < arr.length; i++){
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
}
