package Recursion;

public class FibonacciNumber {
    public static void main(String[] args) {
       System.out.println(fibo(6));
    }


    static int fibo(int n){
        //base class
        if(n < 2){
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);
    }
}
