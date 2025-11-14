package NumberManipulation;

public class FactorialNUmber {
    public static void main(String[] args) {
        int n = 5;
        System.out.println(n);
        System.out.println(factorial(n));
    }

    static long factorial(int n){
        long fact = 1;

        for(int i = 2; i <= n; i++){
            fact *= i;
        }
        return fact;
    }
}
