public class ConsonantAndVowels {
    public static void main(String[] args) {
        String str = "Hello Harshal";
        str = str.toLowerCase();
        System.out.println("String Number: " + str);

        int vowels = 0;
        int consonant = 0;

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                    vowels++;
                }else {
                    consonant++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonant: " + consonant);
    }
}
