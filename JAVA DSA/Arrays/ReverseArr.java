import java.util.Arrays;

public class ReverseArr {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Array before reverse");
        System.out.println(Arrays.toString(arr));

        int start = 0;
        int end = arr.length - 1;

        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--; 
        }
        System.out.println("Array after reverse");
        System.out.println(Arrays.toString(arr));
        }

    }
