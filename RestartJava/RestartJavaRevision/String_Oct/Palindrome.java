public class Palindrome {
    public static void main(String[] args) {
        String str = "hiih";
        System.out.println("String: " + str);
        System.out.println("Check if it's Palindrome: " + checkPalindrome(str));
    }
    static boolean checkPalindrome(String str){
        int start = 0;
        int end = str.length() - 1;
        
        while(start < end){
            if(str.charAt(start) != str.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
