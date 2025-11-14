

public class MaxArr{
    public static void main(String[] args) {
        int[] arr = {10, 78, 6, 56, 23};
        // System.out.println(Arrays.toString(arr));

        // System.out.println("Print maximum element from above array");
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
                System.out.println(max);
            }
        }
    }
}