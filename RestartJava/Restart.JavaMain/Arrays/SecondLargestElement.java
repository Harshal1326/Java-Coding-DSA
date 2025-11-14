import java.util.Arrays;

public class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(arr));

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int num : arr){
            if(num > largest){
                secondLargest = largest;
                largest = secondLargest;
            } else if(num > secondLargest && num != largest){
                secondLargest = num;
            }
        }
        System.out.println(secondLargest);
    }
}
