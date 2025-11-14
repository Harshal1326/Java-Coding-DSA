import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {12, 34, 1, 2, 8, 9};
        int k = 11;
        System.out.println("array: " + Arrays.toString(arr));
        int[] result = twoSum(arr, k);
        System.out.println(result[0] + ", " + result[1]);
    }

    static int[] twoSum(int[] arr, int k){
        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] + arr[j] == k){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
