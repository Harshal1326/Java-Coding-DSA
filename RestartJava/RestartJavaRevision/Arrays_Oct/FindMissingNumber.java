import java.util.Arrays;

public class FindMissingNumber {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(n);
        int[] arr = {1, 2, 4, 5};
        System.out.println("Orignal Array: " + Arrays.toString(arr));
        System.out.println(missingNumber(arr, n));
    }

    static int missingNumber(int[] arr, int n){
        int total = n * (n + 1) / 2;
        int sum = 0;

        for(int num : arr){
            sum = sum + num;
        }
        return total - sum;
    }
}
