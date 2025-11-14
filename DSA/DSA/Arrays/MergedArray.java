import java.util.Arrays;

public class MergedArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 3 ,5 ,7};
        int[] arr2 = {2, 4, 6, 8};
        int[] result = merged(arr1, arr2);
        System.out.println(Arrays.toString(result));
    }

    static int[] merged(int[] arr1, int[] arr2){
        int n1 = arr1.length;
        int n2 = arr2.length;

        int[] merged = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // merge until both arrays have element
        while(i < n1 && j < n2){
            if(arr1[i] <= arr2[j]){
                merged[k++] = arr1[i++];
            }else{
                merged[k++] = arr2[j++];
            }
        }

        // copy remaining elements from arr1
        while (i < n1) {
            merged[k++] = arr1[i++];
        }

        // copy remaining elements from arr2
        while(j < n2){
            merged[k++] = arr2[j++];
        }
        return merged;
    }
}
