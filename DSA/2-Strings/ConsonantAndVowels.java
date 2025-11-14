package Strings;

public class ConsonantAndVowels {
    public static void main(String[] args) {
        String str = "placement".toLowerCase();
        int v = 0;
        int c = 0;
        for(char ch : str.toCharArray()){
            if("aeiou".indexOf(ch) != -1) v++;
            else if(Character.isLetter(ch)) c++;

            System.out.print(ch);
        }
        System.out.println();
        System.out.println("Vowels: " + v);
        System.out.println("Consonant: " + c);
    } 
}
