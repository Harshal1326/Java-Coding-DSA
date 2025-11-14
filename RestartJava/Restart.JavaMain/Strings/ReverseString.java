public class ReverseString {
    public static void main(String[] args) {
        String str = "harshal";
        // char[] arr = str.toCharArray();

        // int left = 0;
        // int right = str.length() - 1;

        // while(left < right){
        //     char temp = arr[left];
        //     arr[left] = arr[right];
        //     arr[right] = temp;

        //     left++;
        //     right--;
        // }

        // str = new String(arr);
        // System.out.println(arr);
        String rev = new StringBuilder(str).reverse().toString();
        System.out.println(rev);
    }
}
