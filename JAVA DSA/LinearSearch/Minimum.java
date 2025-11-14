package LinearSearch;

public class Minimum {
    public static void main(String[] args) {
        int[] arr = {24, 23, 4, -2, 12};
        
        System.out.println(min(arr));
    }
    static int min(int[] arr){
        int ans = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < ans){
                ans = arr[i];
            }
        }
        return ans;
    }
}
