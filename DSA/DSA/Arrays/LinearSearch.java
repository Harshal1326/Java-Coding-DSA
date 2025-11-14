public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {12, 34, 56, 7 ,12};
        int target = 34;
        System.out.println(LS(arr, target));
    }

    static int LS(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }
        for(int i = 0; i < arr.length; i++){
            int element = arr[i];
            if(element == target){
                return i;
            }
        }
        return -1;
    }
}
