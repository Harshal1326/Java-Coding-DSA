package NumberManipulation;

public class GcdQuestion {
    public static void main(String[] args) {
        int a = 56;
        int b = 98;
        System.out.println(gcd(a, b));
    }

    static int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
