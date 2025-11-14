package NumberManipulation;

public class LcmQuestions {
    public static void main(String[] args) {
        int a = 18;
        int b = 12;
        System.out.println(lcm(a, b));
    }

    static int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static int lcm(int a, int b){
        return (a * b) / gcd(a, b);
    }
}
