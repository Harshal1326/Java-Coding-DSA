public class FindSubstring {
    public static void main(String[] args) {
        String str1 = "hello";
        String str2 = "ll";
        System.out.println("index: " + strstr(str1, str2));
    }
    static int strstr(String str1, String str2){
        if(str2.isEmpty()){
            return 0;
        }
        int n = str1.length();
        int m = str2.length();

        for(int i = 0; i < n - m; i++){
            // check character by character
            int j;
            for(j = 0; j < m; j++){
                if(str1.charAt(i + j) != str2.charAt(j)){
                    break;
                }
            }
            // if no match found
            if(j == m){
                return i;
            }
        }
        return -1;
    }
}
