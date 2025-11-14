package Practice.String;

// Reverse a String (without using built-in methods)

public class StringReverse {
    public static void main(String[] args) {
        String str = "harshal";
        System.out.println(str);
        System.out.println(reverse(str));
    }
    static String reverse(String str){

        char[] chars = str.toCharArray();

        int start = 0;
        int end = str.length() - 1;

        while(start < end){
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;
            start++;
            end--;
        }
        return new String(chars);
    }
}
