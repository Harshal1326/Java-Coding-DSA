import java.util.Arrays;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4, 4 ,5};
        System.out.println("array: " + Arrays.toString(arr));

        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    System.out.println("Duplicate element: " + arr[i]);
                }
            }
        }
    }
}