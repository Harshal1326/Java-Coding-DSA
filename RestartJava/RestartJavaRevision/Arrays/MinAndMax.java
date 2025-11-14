import java.util.Arrays;

public class MinAndMax {
    public static void main(String[] args) {
        int[] arr = {1, 2, 6 ,7 , 8 ,9};
        System.out.println(Arrays.toString(arr));

        int max = arr[0];
        int min = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }else if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("Minimum element: " + min);
        System.out.println("Maximum element: " + max);
    }
}
