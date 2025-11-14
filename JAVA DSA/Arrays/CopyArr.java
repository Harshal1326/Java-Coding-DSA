import java.util.Arrays;

public class CopyArr {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40};
        System.out.println("Orignal Array: "+Arrays.toString(arr));



        
        int[] copy = new int[arr.length];
        System.arraycopy(arr, 0, copy, 0, arr.length);
        System.out.println("Copied array: "+ Arrays.toString(copy));
    }
}
