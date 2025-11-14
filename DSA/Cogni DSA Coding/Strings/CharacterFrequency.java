package Strings;
import java.util.HashMap;

public class CharacterFrequency {
    public static void main(String[] args) {
        String str = "hello world";
        countFrq(str);
        
    }

    static void countFrq(String str){
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        System.out.println("Character Frequencies: ");
        for(char c : map.keySet()){
            System.out.println(c + " -> " + map.get(c));
        }
    }
}
