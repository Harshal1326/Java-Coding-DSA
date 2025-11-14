package LinearSearch;

public class Main {
    public static void main(String[] args) {
        int[] nums = {12, 45, 67, 89 ,13, 34};
        int target = 13;

        System.out.println(LinearSearch(nums, target));
    }

    static int LinearSearch(int[] arr, int target){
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
