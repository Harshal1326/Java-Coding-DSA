package Strings;

public class ReversedString{
    public static void main(String[] args) {
        String str = "placement";
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println(reversed);
    }
}