import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int[] arr = {12, 4, 65, 1};
        System.out.println("Before sorting: " + Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("After sorting: "+ Arrays.toString(arr));
    }
}
