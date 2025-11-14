package Strings;

public class isPalindrome{
    public static void main(String[] args){
        String s = "madam";
        System.out.println(s);
        String s1 = "madams";
        String rev = new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(rev));
        System.out.println(s1);
        System.out.println(s1.equals(rev));
    }
}