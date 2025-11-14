package Practice.Arrays;

// Check the Maximum elemnt in arr ?


public class MaxNum {
    public static void main(String[] args){
        int[] arr = {23, 45, 67, 1, 90};
        int max = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
         System.out.println(max);
    }
}
