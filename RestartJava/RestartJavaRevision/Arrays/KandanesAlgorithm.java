import java.util.Arrays;

public class KandanesAlgorithm {
    public static void main(String[] args) {
        int[] arr = {1, -1, 1, -1, 1, 0, 5};
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println(subArraySum(arr));
    }

    static int subArraySum(int[] arr){
        int currSum = arr[0];
        int maxSum = arr[0];

        for(int i = 1; i < arr.length; i++){
            currSum = Math.max(arr[i], currSum + arr[i]);
            maxSum = Math.max(currSum, maxSum);
        }
        return maxSum;
    }
}
