import java.util.Arrays;

public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 0, 2, 6 ,7, 11, 0, 7, 0, 0, 12};
        System.out.println("Arrays: " + Arrays.toString(arr));

        moveZerosToEnd(arr);
        for(int num : arr){
            System.out.print(num + " ");
        }
    }

    static void moveZerosToEnd(int[] arr){
        int n = arr.length;
        int index = 0;

        for(int i = 0; i < n; i++){
            if(arr[i] != 0){
                arr[index++] = arr[i];
            }
        }
        while(index < n){
            arr[index++] = 0;
        }
    }
}
