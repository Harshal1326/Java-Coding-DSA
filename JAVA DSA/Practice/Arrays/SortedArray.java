package Practice.Arrays;

public class SortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 3, 10, 5 , 7};
        boolean isSort = true;

        for(int i = 1; i < arr.length; i++){
            if(arr[i] < arr[i - 1]){
                isSort = false;
                break;
            }
        }
        if(isSort){
            System.out.println("array is sorted");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }
}
