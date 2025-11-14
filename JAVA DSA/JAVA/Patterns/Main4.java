// 0
// 0 1
// 0 1 2

public class Main4 {
    public static void main(String[] args){
        pattern4(4);
    }
    static void pattern4(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
