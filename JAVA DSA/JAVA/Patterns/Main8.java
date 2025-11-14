public class Main8 {
    public static void main(String[] args){
        pattern8(4);
    }
    static void pattern8(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print("* ");
            }
            System.err.println();
        }
    }
}
