package LinearSearch;

public class SearchInRange {
    public static void main(String[] args) {
        int[] nums = {23, 17 , 23, 78, 45, 12};
        int target = 12;

        System.out.println(search(nums, target, 1, 4));
    }

    static int search(int[] arr, int target, int start, int end){
        if(arr.length == 0){
            return -1;
        }

        for(int i = start; i <= end; i++){
            int element = arr[i];
            if(element == target){
                return i;
            }
        }
        return -1;
    }
}
