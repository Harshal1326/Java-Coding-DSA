public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] str = {"flower", "floor", "flight"};
        System.out.println("Longest Common Prefix: " + longestCommonPrefix(str));

    }

    static String longestCommonPrefix(String[] str){
        if(str == null || str.length == 0){
            return "";
        }
        // start with first word as prefix
        String prefix = str[0];

        // compare prefix with each String
        for(int i = 1; i < str.length; i++){
            // Keep reducing prefix until it matches the start of the current string
            while(str[i].indexOf(prefix) != 0){
                prefix = prefix.substring(0, prefix.length() - 1);
                if(prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }
}
