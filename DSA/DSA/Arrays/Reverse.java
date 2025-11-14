// import java.util.Arrays;

// public class Reverse {
//     public static void main(String[] args) {
//         int[] arr = {12, 34, 56, 7 ,12};

//         for(int i = 0; i < arr.length / 2; i++){
//             int temp = arr[i];
//             arr[i] = arr[arr.length - 1 - i];
//             arr[i] = arr[arr.length - 1- i];
//             arr[arr.length - 1- i] = temp;
//         }
//         System.out.println(Arrays.toString(arr));
//     }
// }

import java.util.Arrays;

public class Reverse{
    public static void main(String[] args) {
        int[] arr = {12, 34, 56, 7 ,12};
        reversed(arr);
        System.out.println(Arrays.toString(arr));
        
    }

    static void reversed(int[] arr){
        int start = 0;
        int end = arr.length - 1;

        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start ++;
            end --;
        }
    }
}