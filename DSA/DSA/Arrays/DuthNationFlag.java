import java.util.Arrays;

public class DuthNationFlag {
    public static void main(String[] args) {
        int[] arr = {1, 0 , 1, 0, 2,  0, 2};
        nationFlag(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void nationFlag(int[] arr){
        int low = 0;  // for 0's
        int mid = 0;  // current index
        int high = arr.length - 1;  // for 2's

        while(mid <= high){
            if(arr[mid] == 0){
                swap(arr, low, mid);
                low++;
                mid++;
            }else if(arr[mid] == 1){
                mid++;
            }else{
                swap(arr, mid, high);
                high--;
            }
        }
    }

    private static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
