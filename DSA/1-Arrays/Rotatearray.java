import java.util.Arrays;

public class Rotatearray {
    public static void main(String[] args) {
        // rotate an arraytoi right by 1
        int[] arr = {1, 2, 3, 4 ,5, 6, 7};
        System.out.println("Orignal Array" + Arrays.toString(arr));

        int last = arr[arr.length - 1];
        for(int i = arr.length - 1; i > 0; i--){
            arr[i] = arr[i - 1];
        }
        arr[0] = last;
        System.out.println("Rotated array" + Arrays.toString(arr));
    }
}
