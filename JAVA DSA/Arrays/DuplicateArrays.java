import java.util.Arrays;

public class DuplicateArrays {
    public static void main(String[] args) {
        int[] arr = {12, 56, 45, 12, 4};
        System.out.println("Array: " + Arrays.toString(arr));

        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("Duplicate element : " + arr[i]);
                }
            }
        }
    }
}
