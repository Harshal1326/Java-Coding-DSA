public class ReverseString {
    public static void main(String[] args) {
        String str = "Harshal";
        System.out.println(reverseString(str));
    }

    static String reverseString(String str){
        if(str.isEmpty()) return str;
        return reverseString(str.substring(1)) + str.charAt(0);
    }
}
