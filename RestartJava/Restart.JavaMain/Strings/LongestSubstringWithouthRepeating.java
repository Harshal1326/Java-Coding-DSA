import java.util.HashSet;

public class LongestSubstringWithouthRepeating {
    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println("String: " + str);
        System.out.println("Length of longest substring is: " + lengthOfLongestSubString(str));

    }
    static int lengthOfLongestSubString(String str){
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        
        for(int right = 0; right < str.length(); right++){
            char current = str.charAt(right);

            // if dupicate is fond move left pointer until duplicate is removed
            while(set.contains(current)){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(current);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}