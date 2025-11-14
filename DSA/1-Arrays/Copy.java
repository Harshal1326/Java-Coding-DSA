import java.util.Arrays;

public class Copy {
    public static void main(String[] args) {
        int[] arr = {1 , 2, 5, 6, 7, 9, 10};
        System.out.println("Orignal Array: "+ Arrays.toString(arr));

        int[] copy = new int[arr.length];
        System.arraycopy(arr, 0, copy, 0, arr.length);
        System.out.println("Copied Array: "+ Arrays.toString(copy));
    }
}
