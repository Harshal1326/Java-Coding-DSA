package Strings;

public class ConsonantOrVowels{
    public static void main(String[] args) {
        String str = "placement".toLowerCase();

        int v = 0, c = 0;

        for(char ch : str.toCharArray()){
            if("aeiou".indexOf(ch) != -1) v++;
            else if(Character.isLetter(ch)) c++;
        }
        System.out.println("Cnsonent: " + c + " and Vowels: " + v);
    }
}