import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 8, 9, 10};

        int start = 0;
        int end = arr.length - 1;

        for(int i = 0; i < arr.length / 2; i++){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
