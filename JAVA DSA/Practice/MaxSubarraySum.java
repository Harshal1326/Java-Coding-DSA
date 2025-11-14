package Practice;

// import java.util.Arrays;

public class MaxSubarraySum {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int maxSum = arr[0];
        int curr = arr[0];

        for (int i = 1; i < arr.length; i++) {
            curr = Math.max(arr[i], curr + arr[i]);
            maxSum = Math.max(maxSum, curr);
        }
        System.out.println(maxSum);
    }
}
