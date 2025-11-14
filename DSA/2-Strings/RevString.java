public class RevString{
    public static void main(String[] args) {
        String str1 = "coding is fun !!";

        String[] words = str1.split(" ");

        for(int i = words.length - 1; i >= 0; i--){
            System.out.print(words[i] + " ");
        }
    }
}