public class RemoveDuplicates {
    public static void main(String[] args) {
        String str = "programming";
        System.out.println(str);
        System.out.println(removeDuplicates(str));
    }

    static String removeDuplicates(String str){
        boolean[] seen = new boolean[256];  // 256 is for all ASCII values
        StringBuilder sb = new StringBuilder();

        for(char ch : str.toCharArray()){
            if(!seen[ch]){
                seen[ch] = true;
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}