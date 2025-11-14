import java.util.Arrays;

public class FindMissingNumber {
    public static void main(String[] args) {
        int n = 5;
        int[] arr = {1, 2, 4, 5};
        System.out.println("Arrays: " + Arrays.toString(arr));
        System.out.println("Missing Number: " + missingNumber(arr, n));
    }
    static int missingNumber(int[] arr, int n){
        int total = n * (n + 1) / 2;
        int sum = 0;

        for(int num : arr){
            sum += num;
        }
        return total - sum;
    }
}
