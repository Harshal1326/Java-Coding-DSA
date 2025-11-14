// IFnd minimum element in an array

public class Minimum {
    public static void main(String[] args) {
        int[] arr = {12, 34, 56, 7 ,12};
        int result = mini(arr);
        System.out.println(result);
    }

    static int mini(int[] arr){
        int min = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
}