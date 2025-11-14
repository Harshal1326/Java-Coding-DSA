import java.util.Arrays;

public class KadanesAlgorithm {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4 ,5 ,6, 9};
        System.out.println(Arrays.toString(arr));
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
