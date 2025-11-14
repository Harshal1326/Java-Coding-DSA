package BinarySearch;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        int[] arr = {90, 67, 45, 34, 23, 9, 6, 1, -12, -23};
        int target = 1;

        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans); // Output: 7
    }

    static int orderAgnosticBS(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        boolean isAsc = arr[start] < arr[end]; // true if ascending, false if descending

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAsc) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else { // descending order
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }

        return -1; // target not found
    }
}










// package BinarySearch;

// public class OrderAgnosticBS {
//     public static void main(String[] args) {
//         int[] arr = {90, 67, 45, 34, 23, 9, 6 ,1, -12, -23};
//         int target = 1;

//         int ans = orderAgnosticBS(arr, target);
//         System.out.println(ans);
//     }
//     static int orderAgnosticBS(int[] arr, int target){

//         int start = 0;
//         int end = arr.length - 1;

//         boolean isAsc = arr[start] < arr[end];

//         while(start <= end){
//             int mid = start + (end - start) / 2;

//             if(arr[mid] == target){
//                 return mid;
//             }

//             if(isAsc){
//                 if(target < arr[mid]){
//                     end = mid - 1;
//                 }
//                 else if(target > arr[mid]){
//                     start = mid + 1;
//                 }
//                 else{  // descending 
//                     if(target > arr[mid]){
//                         end = mid - 1;
//                     }
//                     else{
//                         start = mid + 1;
//                     }
//                 }
//             }
//             return -1;
//         }
//     }

// }
