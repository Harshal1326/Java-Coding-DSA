public class BinarySearcha {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5 ,7 ,9, 12, 19 ,23};
        int target = 19;
        int result = search(arr, target);
        System.out.println(result);
    }

    static int search(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target < arr[mid]){
                end = mid - 1;
            }else if(target > arr[mid]){
                start = mid + 1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}
