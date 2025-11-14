import java.util.Arrays;

public class RealocateArraytoEnd {
    public static void main(String[] args) {
        int[] arr = { 0, 12, 0 ,9 ,12};
        moveZeros(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void moveZeros(int[] arr){

        int index = 0;

        // move non zeroes element forward
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 0){
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill the rest with zeroes
        for(int i = index; i < arr.length; i++){
            arr[i] = 0;
        }
    }
}
