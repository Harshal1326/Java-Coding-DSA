// Find Maximum element in an array

public class Maximum {
    public static void main(String[] args) {
        int[] arr = {12, 34, 56, 7 ,12};
        int result = maxi(arr);
        System.out.println(result);
    }

    static int maxi(int[] arr){
        int max = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}
