import java.util.Arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 7, 8, 9, 10};
        System.out.println("Array: " + Arrays.toString(arr));

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > first){
                second = first;
                first = num;
            }
            else if(num > second && num != first){
                second = num;
            }
        }
        System.out.println("Second Largest element in array is: "+ second);
    }
}
