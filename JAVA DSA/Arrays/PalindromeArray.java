import java.util.Arrays;

public class PalindromeArray {
    public static void main(String[] args) {
        int[] arr = {11, 22, 33, 22, 11};
        System.out.println("Array: " + Arrays.toString(arr));

        boolean isPalindrome = true;
        for(int i = 0; i < arr.length / 2; i++){
            if(arr[i] != arr[arr.length - 1- i]){
                isPalindrome = false;
                break;
            }
        }
        if(isPalindrome){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
    } 
}
