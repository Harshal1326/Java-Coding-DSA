package Strings;

public class SubStringProblem {
    public static void main(String[] args) {
        String str = "programming";
        String sub = "gram";
        System.out.println(isSubstring(str, sub));
    }

    static boolean isSubstring(String str, String sub){
        int n = str.length();
        int m = sub.length();

        for(int i= 0; i < n - m; i++){
            if(str.substring(i, i + m).equals(sub)){
                return true;
            }
        }
        return false;
    }
}
