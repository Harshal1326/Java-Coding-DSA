public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "programming";
        System.out.println(str);
        char result = firstNonRepeatingCharacter(str);

        if(result != '\0'){
            System.out.println("First non repeating character: " + result);
        }else{
            System.out.println("Not found");
        }
    }

    static char firstNonRepeatingCharacter(String str){
        int[] freq = new int[256];    // ASCII value

        // count frequence of each character
        for(char ch : str.toCharArray()){
            freq[ch]++;
        }

        for(char ch : str.toCharArray()){
            if(freq[ch] == 1){
                return ch;
            }
        }
        return '\0';
    }
}
