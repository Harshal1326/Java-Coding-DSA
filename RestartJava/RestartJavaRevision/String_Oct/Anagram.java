import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        System.out.println("Enter the String 1: " + str1);
        System.out.println("Enter the String 2: " + str2);

        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        System.out.println("Check if Str1 and Str2 are Anagram: " + Arrays.equals(ch1, ch2));
    }
}